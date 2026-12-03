package ch.admin.bit.jeap.processarchive.domain.archive.type;

import ch.admin.bit.jeap.processarchive.plugin.api.archivedartifact.ArchivedArtifact;
import ch.admin.bit.jeap.processarchive.plugin.api.archivedartifact.ArchivedArtifactType;
import ch.admin.bit.jeap.processarchive.plugin.api.archivedartifact.ArtifactArchivedListener;
import org.junit.jupiter.api.Test;
import org.springframework.boot.LazyInitializationBeanFactoryPostProcessor;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.context.SmartLifecycle;

import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Verifies the Spring lifecycle guarantees of {@link ArchivedArtifactTypeDeclarationNotifier}: the listeners are
 * invoked during the context startup, before lifecycle beans (such as the web server or Kafka listener containers) are
 * started, also with lazy initialization enabled, and an exception thrown by a listener aborts the startup.
 * <p>
 * All state is held by a {@link StartupRecorder} bean of the respective context, so the tests are independent of each
 * other (no static state).
 */
class ArchivedArtifactTypeDeclarationNotifierContextTest {

    private final ApplicationContextRunner contextRunner = new ApplicationContextRunner()
            .withBean(ArchiveTypeRepository.class, () -> new ArchiveTypeRepository(List.of(List::of)))
            .withBean(StartupRecorder.class)
            .withBean(LifecycleProbe.class)
            .withBean(ArchivedArtifactTypeDeclarationNotifier.class);

    @Test
    void listenerIsInvokedBeforeLifecycleBeansAreStarted() {
        contextRunner.withBean(RecordingListener.class).run(context -> {
            assertThat(context).hasNotFailed();
            StartupRecorder recorder = context.getBean(StartupRecorder.class);
            assertThat(recorder.listenerInvocations).isEqualTo(1);
            assertThat(recorder.lifecycleStartedWhenListenerInvoked).isFalse();
            assertThat(recorder.lifecycleStarted).isTrue();
        });
    }

    /**
     * Spring Boot's LazyInitializationBeanFactoryPostProcessor (spring.main.lazy-initialization=true) excludes
     * SmartInitializingSingletons from lazy initialization. Guards against losing the startup callback if this changes.
     */
    @Test
    void lazyInitializationEnabled_listenerIsInvokedNevertheless() {
        contextRunner.withBean(RecordingListener.class)
                .withInitializer(context -> context.addBeanFactoryPostProcessor(new LazyInitializationBeanFactoryPostProcessor()))
                .run(context -> {
                    assertThat(context).hasNotFailed();
                    assertThat(context.getBean(StartupRecorder.class).listenerInvocations).isEqualTo(1);
                });
    }

    @Test
    void listenerThrows_contextFailsToStart_andLifecycleBeansAreNotStarted() {
        contextRunner.withBean(ThrowingListener.class).run(context -> {
            assertThat(context).hasFailed();
            assertThat(context.getStartupFailure())
                    .isInstanceOf(RecorderCarryingException.class)
                    .hasMessage("archive types rejected");
            // The failed context is closed, its recorder is handed over by the exception
            StartupRecorder recorder = ((RecorderCarryingException) context.getStartupFailure()).recorder;
            assertThat(recorder.lifecycleStarted).isFalse();
        });
    }

    /**
     * State of one application context
     */
    static class StartupRecorder {
        volatile int listenerInvocations;
        volatile boolean lifecycleStarted;
        volatile boolean lifecycleStartedWhenListenerInvoked;
    }

    /**
     * Stands in for lifecycle beans like the web server, which must not be started before the listener ran. The Kafka
     * message consumers are started by EventListenerInitializer, see ArchivedArtifactTypeDeclarationNotifierStartupTest
     */
    static class LifecycleProbe implements SmartLifecycle {
        private final StartupRecorder recorder;

        LifecycleProbe(StartupRecorder recorder) {
            this.recorder = recorder;
        }

        @Override
        public void start() {
            recorder.lifecycleStarted = true;
        }

        @Override
        public void stop() {
            recorder.lifecycleStarted = false;
        }

        @Override
        public boolean isRunning() {
            return recorder.lifecycleStarted;
        }
    }

    static class RecordingListener implements ArtifactArchivedListener {
        private final StartupRecorder recorder;

        RecordingListener(StartupRecorder recorder) {
            this.recorder = recorder;
        }

        @Override
        public void onArtifactArchived(ArchivedArtifact archivedArtifact) {
            // not relevant for these tests
        }

        @Override
        public void archivedArtifactTypesDeclared(Set<ArchivedArtifactType> archivedArtifactTypes) {
            recorder.listenerInvocations++;
            recorder.lifecycleStartedWhenListenerInvoked = recorder.lifecycleStarted;
        }
    }

    static class ThrowingListener implements ArtifactArchivedListener {
        private final StartupRecorder recorder;

        ThrowingListener(StartupRecorder recorder) {
            this.recorder = recorder;
        }

        @Override
        public void onArtifactArchived(ArchivedArtifact archivedArtifact) {
            // not relevant for these tests
        }

        @Override
        public void archivedArtifactTypesDeclared(Set<ArchivedArtifactType> archivedArtifactTypes) {
            throw new RecorderCarryingException(recorder);
        }
    }

    /**
     * Carries the recorder of the failed (and therefore closed) context to the assertions
     */
    static class RecorderCarryingException extends IllegalStateException {
        private final transient StartupRecorder recorder;

        RecorderCarryingException(StartupRecorder recorder) {
            super("archive types rejected");
            this.recorder = recorder;
        }
    }
}
