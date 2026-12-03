package ch.admin.bit.jeap.test.processarchive;

import ch.admin.bit.jeap.processarchive.kafka.ArtifactArchivedListenerStub;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

@TestConfiguration
public class ArtifactArchivedListenerStubConfig {

    @Bean
    public ArtifactArchivedListenerStub artifactArchivedListenerStub() {
        return new ArtifactArchivedListenerStub();
    }
}
