package ch.admin.bit.jeap.processarchive.configonly;

import ch.admin.bit.jeap.processarchive.kafka.ArtifactArchivedListenerStub;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
class ArtifactArchivedListenerStubConfig {

    @Bean
    ArtifactArchivedListenerStub artifactArchivedListenerStub() {
        return new ArtifactArchivedListenerStub();
    }
}
