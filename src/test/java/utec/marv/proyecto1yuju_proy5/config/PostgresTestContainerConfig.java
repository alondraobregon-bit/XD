package utec.marv.proyecto1yuju_proy5.config;

import org.junit.jupiter.api.Test;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.assertj.core.api.Assertions.assertThat;

@Testcontainers(disabledWithoutDocker = true)
class PostgresTestContainerConfig {
    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine")
            .withDatabaseName("studyhub")
            .withUsername("test")
            .withPassword("test");

    @Test
    void shouldStartPostgresContainerWhenDockerIsAvailable() {
        assertThat(postgres.isRunning()).isTrue();
    }
}
