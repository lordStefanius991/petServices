package it.nesea.joboffer.jobofferservice;

import it.nesea.joboffer.common.SecurityConfig;
import it.nesea.joboffer.jobofferservice.database.model.User;
import it.nesea.joboffer.jobofferservice.database.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

import java.util.List;
import java.util.Map;

@Slf4j
@PropertySource("file://${main.configuration.file}")
@PropertySource("file://${messages.config.file}")
@PropertySource("classpath:openapi.properties")
@EnableMongoRepositories
@ComponentScan(basePackages = {"it.nesea.joboffer.*"})
@SpringBootApplication
public class JobOfferServiceApp {

    public static void main(String[] args) {
        SpringApplication.run(JobOfferServiceApp.class, args);
    }

    @Bean
    public CommandLineRunner run(UserRepository userRepository, SecurityConfig securityConfig){
        return args -> {
            log.debug("Cancello tutti gli utenti");
            userRepository.deleteAll();
            log.debug("Li ricreo dal file di properties");
            Map<String, List<String>> users = securityConfig.getUsers();
            users.entrySet().stream().forEach(m -> {
                String userPass = m.getKey();
                List<String> roles = m.getValue();
                String[] split = userPass.split("_");
                User user = new User(split[0], split[1], roles);
                userRepository.save(user);
            });
            log.debug("Salvati nuovi utenti");
        };
    }

}
