package utec.marv.proyecto1yuju_proy5;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@EnableAsync
@EnableTransactionManagement
@ConfigurationPropertiesScan
@SpringBootApplication
public class Proyecto1YujuProy5Application {

    public static void main(String[] args) {
        SpringApplication.run(Proyecto1YujuProy5Application.class, args);
    }

}
