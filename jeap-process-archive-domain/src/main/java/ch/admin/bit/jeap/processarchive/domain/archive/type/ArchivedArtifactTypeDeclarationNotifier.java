package ch.admin.bit.jeap.processarchive.domain.archive.type;

import ch.admin.bit.jeap.processarchive.plugin.api.archivedartifact.ArchivedArtifactType;
import ch.admin.bit.jeap.processarchive.plugin.api.archivedartifact.ArtifactArchivedListener;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.SmartInitializingSingleton;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Reports the archive types known to the instance to all {@link ArtifactArchivedListener}s at startup.
 * <p>
 * Runs in {@link SmartInitializingSingleton#afterSingletonsInstantiated()}, i.e. after all singletons (including the
 * archive type repository) have been instantiated, but before the context is refreshed completely: before lifecycle
 * beans (e.g. the web server and the backfill command consumer) are started, and before the
 * {@code ApplicationStartedEvent} is published, on which {@code EventListenerInitializer} starts the Kafka message
 * consumers. An exception thrown by a listener thus aborts the startup before any message is consumed. Spring Boot
 * excludes {@link SmartInitializingSingleton}s from lazy initialization, so this also holds with
 * {@code spring.main.lazy-initialization=true}.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ArchivedArtifactTypeDeclarationNotifier implements SmartInitializingSingleton {

    private static final Comparator<ArchivedArtifactType> ORDER = Comparator.comparing(ArchivedArtifactType::getSystem)
            .thenComparing(ArchivedArtifactType::getName)
            .thenComparingInt(ArchivedArtifactType::getVersion);

    private final ArchiveTypeRepository archiveTypeRepository;
    private final List<ArtifactArchivedListener> artifactArchivedListeners;

    @Override
    public void afterSingletonsInstantiated() {
        Set<ArchivedArtifactType> archivedArtifactTypes = collectArchivedArtifactTypes();
        log.info("Reporting {} archive types to {} artifact archived listeners",
                archivedArtifactTypes.size(), artifactArchivedListeners.size());
        artifactArchivedListeners.forEach(listener -> listener.archivedArtifactTypesDeclared(archivedArtifactTypes));
    }

    /**
     * @return Distinct archive types, ordered by system, name and version, as an unmodifiable set handed over to the
     * plugins
     */
    Set<ArchivedArtifactType> collectArchivedArtifactTypes() {
        return archiveTypeRepository.getAllTypes().stream()
                .map(ArchivedArtifactTypeDeclarationNotifier::toArchivedArtifactType)
                .sorted(ORDER)
                .collect(Collectors.collectingAndThen(
                        Collectors.toCollection(LinkedHashSet::new), Collections::unmodifiableSet));
    }

    private static ArchivedArtifactType toArchivedArtifactType(ArchiveTypeInfo typeInfo) {
        return ArchivedArtifactType.builder()
                .system(typeInfo.getSystem())
                .name(typeInfo.getName())
                .version(typeInfo.getVersion())
                .referenceIdType(typeInfo.getReferenceIdType())
                .build();
    }
}
