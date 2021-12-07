package it.nesea.joboffer.jobofferservice.service.utente;

import lombok.AllArgsConstructor;
import org.passay.*;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.EnumerablePropertySource;
import org.springframework.core.env.MutablePropertySources;

import java.util.Arrays;
import java.util.Properties;
import java.util.stream.StreamSupport;


@AllArgsConstructor
public class PasswordHandler {

    private ConfigurableEnvironment configurableEnvironment;

    public PasswordValidator configureValidator(){
        Properties props = new Properties();
        MutablePropertySources propSrcs = configurableEnvironment.getPropertySources();
        StreamSupport.stream(propSrcs.spliterator(), false)
                .filter(p -> p.getName().contains("messages.properties"))
                .filter(EnumerablePropertySource.class::isInstance)
                .map(ps -> ((EnumerablePropertySource) ps).getPropertyNames())
                .flatMap(Arrays::stream)
                .forEach(propName -> props.setProperty(propName, configurableEnvironment.getProperty(propName)));

        MessageResolver resolver = new PropertiesMessageResolver(props);

        return new PasswordValidator(resolver,
                Arrays.asList(
                        new LengthRule(8, 30),
                        new CharacterRule(EnglishCharacterData.Digit, 1),
                        new CharacterRule(EnglishCharacterData.Alphabetical, 1),
                        new IllegalCharacterRule(EnglishCharacterData.Special.getCharacters().toCharArray()),
                        new WhitespaceRule()));
    }

    public boolean contains(String password, String... words){

        for(String s : words){
            if (password.contains(s)){
                return true;
            }
        }

        return false;
    }
}
