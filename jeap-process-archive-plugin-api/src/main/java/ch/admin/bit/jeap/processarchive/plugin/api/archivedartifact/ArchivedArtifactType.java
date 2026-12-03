package ch.admin.bit.jeap.processarchive.plugin.api.archivedartifact;

import lombok.Builder;
import lombok.NonNull;
import lombok.Value;

/**
 * An archive type version known to the process archive service instance, i.e. a type of artifact the instance can
 * archive, together with the type of the reference ID of its artifacts. Every {@link ArchivedArtifact} of this archive
 * type carries {@link #getReferenceIdType()} as {@link ArchivedArtifact#getReferenceIdType()}.
 * <p>
 * The archive type of an artifact is only determined when a message is processed (by the archive data provider or the
 * remote data endpoint), there is thus no link between an archive type and the message configuration (and its
 * feature flag) producing it.
 */
@Value
@Builder
public class ArchivedArtifactType {
    /**
     * System of the archive type, e.g. {@code JME}
     */
    @NonNull
    String system;
    /**
     * Name of the archive type, e.g. {@code Decree}. Corresponds to {@code ArchiveData#getSchema()}.
     */
    @NonNull
    String name;
    /**
     * Version of the archive type. Corresponds to {@code ArchiveData#getSchemaVersion()}.
     */
    int version;
    /**
     * Type of the reference ID of the artifacts of this archive type
     */
    @NonNull
    String referenceIdType;
}
