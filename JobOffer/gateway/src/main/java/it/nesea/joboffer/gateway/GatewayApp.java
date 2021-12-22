package it.nesea.joboffer.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;

@PropertySource("file://${main.configuration.file}")
@ComponentScan(basePackages = {"it.nesea.joboffer.*"})
@SpringBootApplication
public class GatewayApp {

    public static void main(String ...args){
        SpringApplication.run(GatewayApp.class, args);
    }

}
