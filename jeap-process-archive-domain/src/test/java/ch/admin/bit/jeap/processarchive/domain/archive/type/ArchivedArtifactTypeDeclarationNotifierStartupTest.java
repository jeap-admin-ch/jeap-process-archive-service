package ch.admin.bit.jeap.processarchive.domain.archive.type;

import ch.admin.bit.jeap.processarchive.domain.configuration.MessageArchiveConfigurationRepository;
import ch.admin.bit.jeap.processarchive.domain.event.EventListenerInitializer;
import ch.admin.bit.jeap.processarchive.domain.event.MessageListenerAdapter;
import ch.admin.bit.jeap.processarchive.plugin.api.archivedartifact.ArchivedArtifact;
import ch.admin.bit.jeap.processarchive.plugin.api.archivedartifact.ArchivedArtifactType;
import ch.admin.bit.jeap.processarchive.plugin.api.archivedartifact.ArtifactArchivedListener;
import org.junit.jupiter.api.Test;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;

/**
 * Verifies the startup order against the component actually starting the Kafka message consumers, the real
 * {@link EventListenerInitializer} (with a recording {@link MessageListenerAdapter} instead of Kafka): the listener
 * must have been invoked before the message consumers are started, and an exception thrown by it must abort the
 * startup before they are started. Fails if the consumers are ever started earlier, e.g. on bean initialization.
 */
class ArchivedArtifactTypeDeclarationNotifierStartupTest {

    @Test
    void listenerIsInvokedBeforeMessageConsumersAreStarted() {
        try (ConfigurableApplicationContext context = run(RecordingListenerConfig.class)) {
            StartupRecorder recorder = context.getBean(StartupRecorder.class);
            assertThat(recorder.listenerInvocations).isEqualTo(1);
            assertThat(recorder.consumersStarted).isTrue();
            assertThat(recorder.consumersStartedWhenListenerInvoked).isFalse();
        }
    }

    @Test
    void listenerThrows_startupFails_andMessageConsumersAreNeverStarted() {
        assertThatThrownBy(() -> run(ThrowingListenerConfig.class).close())
                .isInstanceOf(RecorderCarryingException.class)
                .satisfies(e -> assertThat(((RecorderCarryingException) e).recorder.consumersStarted).isFalse());
    }

    private static ConfigurableApplicationContext run(Class<?> listenerConfig) {
        return new SpringApplicationBuilder(CommonConfig.class, listenerConfig)
                .web(WebApplicationType.NONE)
                .logStartupInfo(false)
                .run();
    }

    @Configuration(proxyBeanMethods = false)
    @Import({ArchivedArtifactTypeDeclarationNotifier.class, EventListenerInitializer.class})
    static class CommonConfig {
        @Bean
        StartupRecorder startupRecorder() {
            return new StartupRecorder();
        }

        @Bean
        ArchiveTypeRepository archiveTypeRepository() {
            return new ArchiveTypeRepository(List.of(List::of));
        }

        /**
         * Records the start of the message consumers by EventListenerInitializer instead of starting Kafka consumers
         */
        @Bean
        MessageListenerAdapter messageListenerAdapter(StartupRecorder recorder) {
            return configurations -> recorder.consumersStarted = true;
        }

        @Bean
        MessageArchiveConfigurationRepository messageArchiveConfigurationRepository() {
            return mock(MessageArchiveConfigurationRepository.class);
        }
    }

    @Configuration(proxyBeanMethods = false)
    static class RecordingListenerConfig {
        @Bean
        ArtifactArchivedListener artifactArchivedListener(StartupRecorder recorder) {
            return new ArtifactArchivedListener() {
                @Override
                public void onArtifactArchived(ArchivedArtifact archivedArtifact) {
                    // not relevant for this test
                }

                @Override
                public void archivedArtifactTypesDeclared(Set<ArchivedArtifactType> archivedArtifactTypes) {
                    recorder.listenerInvocations++;
                    recorder.consumersStartedWhenListenerInvoked = recorder.consumersStarted;
                }
            };
        }
    }

    @Configuration(proxyBeanMethods = false)
    static class ThrowingListenerConfig {
        @Bean
        ArtifactArchivedListener artifactArchivedListener(StartupRecorder recorder) {
            return new ArtifactArchivedListener() {
                @Override
                public void onArtifactArchived(ArchivedArtifact archivedArtifact) {
                    // not relevant for this test
                }

                @Override
                public void archivedArtifactTypesDeclared(Set<ArchivedArtifactType> archivedArtifactTypes) {
                    throw new RecorderCarryingException(recorder);
                }
            };
        }
    }

    static class StartupRecorder {
        volatile int listenerInvocations;
        volatile boolean consumersStarted;
        volatile boolean consumersStartedWhenListenerInvoked;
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
