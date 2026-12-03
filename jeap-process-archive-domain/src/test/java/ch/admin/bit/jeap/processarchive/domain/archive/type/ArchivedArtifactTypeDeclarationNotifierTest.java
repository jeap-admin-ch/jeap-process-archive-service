package ch.admin.bit.jeap.processarchive.domain.archive.type;

import ch.admin.bit.jeap.processarchive.plugin.api.archivedartifact.ArchivedArtifactType;
import ch.admin.bit.jeap.processarchive.plugin.api.archivedartifact.ArtifactArchivedListener;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.anySet;
import static org.mockito.Mockito.*;

class ArchivedArtifactTypeDeclarationNotifierTest {

    private static final ArchiveTypeInfo DECREE_V1 = type("JME", "Decree", 1, "ch.admin.bit.jme.DecreeId");
    private static final ArchiveTypeInfo DECREE_V2 = type("JME", "Decree", 2, "ch.admin.bit.jme.DecreeId");
    private static final ArchiveTypeInfo DOCUMENT = type("JME", "Document", 1, "ch.admin.bit.jme.DocumentId");
    private static final ArchiveTypeInfo OTHER_SYSTEM_DECREE = type("ABC", "Decree", 1, "ch.admin.bit.abc.DecreeId");

    @Test
    @SuppressWarnings("unchecked")
    void afterSingletonsInstantiated_reportsAllArchiveTypesToAllListeners_orderedBySystemNameAndVersion() {
        ArtifactArchivedListener listener1 = mock(ArtifactArchivedListener.class);
        ArtifactArchivedListener listener2 = mock(ArtifactArchivedListener.class);
        var notifier = new ArchivedArtifactTypeDeclarationNotifier(
                repository(DOCUMENT, DECREE_V2, OTHER_SYSTEM_DECREE, DECREE_V1), List.of(listener1, listener2));

        notifier.afterSingletonsInstantiated();

        ArgumentCaptor<Set<ArchivedArtifactType>> captor = ArgumentCaptor.forClass(Set.class);
        verify(listener1).archivedArtifactTypesDeclared(captor.capture());
        assertThat(captor.getValue()).containsExactly(
                archivedArtifactType("ABC", "Decree", 1, "ch.admin.bit.abc.DecreeId"),
                archivedArtifactType("JME", "Decree", 1, "ch.admin.bit.jme.DecreeId"),
                archivedArtifactType("JME", "Decree", 2, "ch.admin.bit.jme.DecreeId"),
                archivedArtifactType("JME", "Document", 1, "ch.admin.bit.jme.DocumentId"));
        verify(listener2).archivedArtifactTypesDeclared(captor.getValue());
    }

    @Test
    @SuppressWarnings("unchecked")
    void afterSingletonsInstantiated_reportedSetIsUnmodifiable() {
        ArtifactArchivedListener listener = mock(ArtifactArchivedListener.class);
        var notifier = new ArchivedArtifactTypeDeclarationNotifier(repository(DECREE_V1), List.of(listener));

        notifier.afterSingletonsInstantiated();

        ArgumentCaptor<Set<ArchivedArtifactType>> captor = ArgumentCaptor.forClass(Set.class);
        verify(listener).archivedArtifactTypesDeclared(captor.capture());
        Set<ArchivedArtifactType> reported = captor.getValue();
        assertThatThrownBy(reported::clear).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void afterSingletonsInstantiated_noArchiveTypes_reportsEmptySet() {
        ArtifactArchivedListener listener = mock(ArtifactArchivedListener.class);
        var notifier = new ArchivedArtifactTypeDeclarationNotifier(repository(), List.of(listener));

        notifier.afterSingletonsInstantiated();

        verify(listener).archivedArtifactTypesDeclared(Set.of());
    }

    @Test
    void afterSingletonsInstantiated_noListeners_completesWithoutException() {
        var notifier = new ArchivedArtifactTypeDeclarationNotifier(repository(DECREE_V1), List.of());

        assertThatCode(notifier::afterSingletonsInstantiated).doesNotThrowAnyException();
    }

    @Test
    void afterSingletonsInstantiated_sameArchiveTypeFromTwoProviders_isReportedOnceWithReferenceIdTypeOfFirstProvider() {
        ArtifactArchivedListener listener = mock(ArtifactArchivedListener.class);
        ArchiveTypeInfo decreeV1FromSecondProvider = type("JME", "Decree", 1, "ch.admin.bit.jme.OtherDecreeId");
        var repository = new ArchiveTypeRepository(List.of(
                () -> List.of(DECREE_V1),
                () -> List.of(decreeV1FromSecondProvider, DOCUMENT)));
        var notifier = new ArchivedArtifactTypeDeclarationNotifier(repository, List.of(listener));

        notifier.afterSingletonsInstantiated();

        verify(listener).archivedArtifactTypesDeclared(Set.of(
                archivedArtifactType("JME", "Decree", 1, "ch.admin.bit.jme.DecreeId"),
                archivedArtifactType("JME", "Document", 1, "ch.admin.bit.jme.DocumentId")));
    }

    @Test
    void afterSingletonsInstantiated_firstListenerFails_failsFast_followingListenersAreNotInvoked() {
        ArtifactArchivedListener failingListener = mock(ArtifactArchivedListener.class);
        ArtifactArchivedListener followingListener = mock(ArtifactArchivedListener.class);
        doThrow(new IllegalStateException("rejected")).when(failingListener).archivedArtifactTypesDeclared(anySet());
        var notifier = new ArchivedArtifactTypeDeclarationNotifier(
                repository(DECREE_V1), List.of(failingListener, followingListener));

        assertThatThrownBy(notifier::afterSingletonsInstantiated)
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("rejected");
        verifyNoInteractions(followingListener);
    }

    @Test
    void afterSingletonsInstantiated_listenerFails_exceptionIsPropagated() {
        ArtifactArchivedListener listener = mock(ArtifactArchivedListener.class);
        doThrow(new IllegalStateException("rejected")).when(listener).archivedArtifactTypesDeclared(anySet());
        var notifier = new ArchivedArtifactTypeDeclarationNotifier(repository(DECREE_V1), List.of(listener));

        assertThatThrownBy(notifier::afterSingletonsInstantiated)
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("rejected");
    }

    private static ArchiveTypeRepository repository(ArchiveTypeInfo... types) {
        return new ArchiveTypeRepository(List.of(() -> List.of(types)));
    }

    private static ArchiveTypeInfo type(String system, String name, int version, String referenceIdType) {
        return ArchiveTypeInfo.builder()
                .system(system).name(name).version(version)
                .referenceIdType(referenceIdType).expirationDays(30)
                .build();
    }

    private static ArchivedArtifactType archivedArtifactType(String system, String name, int version, String referenceIdType) {
        return ArchivedArtifactType.builder()
                .system(system).name(name).version(version).referenceIdType(referenceIdType)
                .build();
    }
}
