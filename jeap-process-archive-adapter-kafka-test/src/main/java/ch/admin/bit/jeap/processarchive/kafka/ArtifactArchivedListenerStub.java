package ch.admin.bit.jeap.processarchive.kafka;

import ch.admin.bit.jeap.processarchive.plugin.api.archivedartifact.ArchivedArtifact;
import ch.admin.bit.jeap.processarchive.plugin.api.archivedartifact.ArchivedArtifactType;
import ch.admin.bit.jeap.processarchive.plugin.api.archivedartifact.ArtifactArchivedListener;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Records every interaction instead of mocking {@link ArtifactArchivedListener}, so that the recorded startup
 * invocation of {@link #archivedArtifactTypesDeclared(Set)} stays visible across test methods of a class sharing the
 * same (cached) Spring context: unlike a {@code @MockitoBean}, this bean is never reset between tests.
 */
public class ArtifactArchivedListenerStub implements ArtifactArchivedListener {

    // Written from Kafka consumer threads, read from the test thread: CopyOnWriteArrayList instead of ArrayList
    private final List<ArchivedArtifact> archivedArtifacts = new CopyOnWriteArrayList<>();
    private final List<Set<ArchivedArtifactType>> declaredArchiveTypes = new CopyOnWriteArrayList<>();

    /**
     * @return All artifacts archived so far, across every test method sharing this bean's (cached) Spring context
     */
    public List<ArchivedArtifact> getArchivedArtifacts() {
        return List.copyOf(archivedArtifacts);
    }

    /**
     * @return The archive types reported by each invocation of {@link #archivedArtifactTypesDeclared(Set)}, normally
     * exactly one entry: the method is invoked once per application context, at startup
     */
    public List<Set<ArchivedArtifactType>> getDeclaredArchiveTypes() {
        return List.copyOf(declaredArchiveTypes);
    }

    @Override
    public void onArtifactArchived(ArchivedArtifact archivedArtifact) {
        archivedArtifacts.add(archivedArtifact);
    }

    @Override
    public void archivedArtifactTypesDeclared(Set<ArchivedArtifactType> archivedArtifactTypes) {
        declaredArchiveTypes.add(archivedArtifactTypes);
    }
}
