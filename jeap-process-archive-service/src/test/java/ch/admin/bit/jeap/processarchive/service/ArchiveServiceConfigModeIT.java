package ch.admin.bit.jeap.processarchive.service;

import ch.admin.bit.jeap.crypto.api.KeyIdCryptoService;
import ch.admin.bit.jeap.crypto.api.KeyReferenceCryptoService;
import ch.admin.bit.jeap.messaging.avro.AvroMessage;
import ch.admin.bit.jeap.messaging.avro.AvroMessageKey;
import ch.admin.bit.jeap.messaging.kafka.test.KafkaIntegrationTestBase;
import ch.admin.bit.jeap.processarchive.domain.archive.ArchiveArtifactIdempotenceId;
import ch.admin.bit.jeap.processarchive.event.test2.TestDomain2Event;
import ch.admin.bit.jeap.processarchive.kafka.ArtifactArchivedListenerStub;
import ch.admin.bit.jeap.processarchive.kafka.KafkaMessageConsumerFactory;
import ch.admin.bit.jeap.processarchive.kafka.TestDomain2EventBuilder;
import ch.admin.bit.jeap.processarchive.objectstorage.ObjectStorageConfiguration;
import ch.admin.bit.jeap.processarchive.plugin.api.archivedartifact.ArchivedArtifact;
import ch.admin.bit.jeap.processarchive.plugin.api.archivedartifact.ArchivedArtifactType;
import ch.admin.bit.jeap.test.processarchive.ArtifactArchivedListenerStubConfig;
import ch.admin.bit.jeap.test.processarchive.TestTypeLoaderConfig;
import org.awaitility.Awaitility;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.test.utils.ContainerTestUtils;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.time.Duration;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@ActiveProfiles({ObjectStorageConfiguration.JEAP_PAS_TEST_INMEMORY_PROFILE, "config-mode"})
@SpringBootTest(classes = ProcessArchiveApplication.class)
@Import({HashProviderTestConfig.class, TestTypeLoaderConfig.class, PostgresTestContainerBase.class, ArtifactArchivedListenerStubConfig.class})
class ArchiveServiceConfigModeIT extends KafkaIntegrationTestBase {

    private static final String DOMAIN_EVENT_TOPIC = "test-event-2";
    private static final String PAYLOAD_DATA = "config-mode-payload";
    private static final String EVENT_IDEMPOTENCE_ID = UUID.randomUUID().toString();

    @Autowired
    private KafkaTemplate<AvroMessageKey, AvroMessage> kafkaTemplate;
    @Autowired
    private KafkaMessageConsumerFactory kafkaMessageConsumerFactory;
    // Never reset: records every interaction instead of being verified, so the startup invocation of
    // archivedArtifactTypesDeclared stays visible across the test methods of this class (shared, cached context)
    @Autowired
    private ArtifactArchivedListenerStub artifactArchivedListenerStub;
    @MockitoBean
    private KeyReferenceCryptoService keyReferenceCryptoService;
    @MockitoBean
    private KeyIdCryptoService keyIdCryptoService;

    @Test
    void when_eventReceived_withConfigAndClasspathTypes_then_shouldArchiveData() throws Exception {
        // given
        TestDomain2Event testDomainEvent = TestDomain2EventBuilder.builder()
                .idempotenceId(EVENT_IDEMPOTENCE_ID)
                .payloadData(PAYLOAD_DATA)
                .build();
        int archivedBefore = artifactArchivedListenerStub.getArchivedArtifacts().size();

        // when
        kafkaTemplate.send(DOMAIN_EVENT_TOPIC, testDomainEvent).get();

        // then
        Awaitility.await().atMost(Duration.ofMillis(TEST_TIMEOUT))
                .until(() -> artifactArchivedListenerStub.getArchivedArtifacts().size() > archivedBefore);

        ArchivedArtifact archivedArtifact = artifactArchivedListenerStub.getArchivedArtifacts().getLast();
        assertThat(archivedArtifact.getProcessId()).isEqualTo(testDomainEvent.getProcessId());
        assertThat(archivedArtifact.getIdempotenceId()).isEqualTo(
                ArchiveArtifactIdempotenceId.create("TestDomain2Event", EVENT_IDEMPOTENCE_ID,
                        "JME", "Decree", archivedArtifact.getArchiveData().getReferenceId(), null));
        assertThat(archivedArtifact.getReferenceIdType()).isEqualTo("ch.admin.bit.jeap.audit.type.JmeDecreeArtifact");
        assertThat(archivedArtifact.getExpirationDays()).isEqualTo(30);
        assertThat(archivedArtifact.getArchiveData()).isNotNull();
        assertThat(archivedArtifact.getArchiveData().getContentType()).isEqualTo("avro/binary");
    }

    /**
     * The archive types of both providers are reported at startup in one call: the Avro archive types on the
     * classpath (Decree v1 and v2 by TestTypeLoaderConfig) and the archive types of the configuration
     * (ConfigModeOnlyType, and Decree v1, which duplicates the Avro archive type and is reported once).
     */
    @Test
    void archivedArtifactTypesDeclared_reportsClasspathAndConfigArchiveTypesOnce() {
        assertThat(artifactArchivedListenerStub.getDeclaredArchiveTypes()).containsExactly(Set.of(
                archivedArtifactType("Decree", 1, "ch.admin.bit.jeap.audit.type.JmeDecreeArtifact"),
                archivedArtifactType("Decree", 2, "ch.admin.bit.jeap.audit.type.JmeDecreeArtifact"),
                archivedArtifactType("ConfigModeOnlyType", 1, "ch.admin.bit.jeap.audit.type.JmeConfigModeOnlyArtifact")));
    }

    private static ArchivedArtifactType archivedArtifactType(String name, int version, String referenceIdType) {
        return ArchivedArtifactType.builder()
                .system("JME").name(name).version(version).referenceIdType(referenceIdType)
                .build();
    }

    @BeforeEach
    void setUp() {
        kafkaMessageConsumerFactory.getContainers().forEach(c -> ContainerTestUtils.waitForAssignment(c, 1));
    }
}
