package ch.admin.bit.jeap.processarchive.plugin.api.archivedartifact;

import java.util.Set;

public interface ArtifactArchivedListener {

    void onArtifactArchived(ArchivedArtifact archivedArtifact);

    /**
     * Invoked once at startup, after the archive types have been loaded and before any message is consumed. Reports
     * the distinct set of all archive types known to the process archive service instance (Avro archive types
     * registered by an {@code ArchiveTypeProvider} and archive types defined in the configuration), with the type of
     * the reference ID of their artifacts. The archive types are reported independently of the feature flags of the
     * message configurations. If the method throws an exception, the startup of the process archive service instance
     * is aborted, and the listeners following it are not invoked. The default implementation does nothing.
     *
     * @param archivedArtifactTypes Distinct archive types known to the instance (may be empty)
     */
    default void archivedArtifactTypesDeclared(Set<ArchivedArtifactType> archivedArtifactTypes) {
        // no-op by default
    }
}
