package it.nesea.joboffer.jobofferservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@PropertySource("file://${main.configuration.file}")
@PropertySource("file://${messages.config.file}")
@PropertySource("classpath:openapi.properties")
@EnableMongoRepositories
@SpringBootApplication
public class StartApplication {

    public static void main(String[] args) {
        SpringApplication.run(StartApplication.class, args);
    }
}
