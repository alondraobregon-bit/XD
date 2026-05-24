package utec.proyectoyuju;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@EnableAsync
@EnableTransactionManagement
@ConfigurationPropertiesScan
@SpringBootApplication
public class ProyectoYujuApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProyectoYujuApplication.class, args);
    }

}
