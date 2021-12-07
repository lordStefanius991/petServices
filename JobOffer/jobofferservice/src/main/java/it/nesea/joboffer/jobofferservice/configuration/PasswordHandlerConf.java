package it.nesea.joboffer.jobofferservice.configuration;

import it.nesea.joboffer.jobofferservice.service.utente.PasswordHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.ConfigurableEnvironment;

@Configuration
public class PasswordHandlerConf {

    private ConfigurableEnvironment configurableEnvironment;

    @Bean
    public PasswordHandler passwordHandler(){
        return new PasswordHandler(configurableEnvironment);
    }

    @Autowired
    public void setConfigurableEnvironment(ConfigurableEnvironment configurableEnvironment) {
        this.configurableEnvironment = configurableEnvironment;
    }


}
