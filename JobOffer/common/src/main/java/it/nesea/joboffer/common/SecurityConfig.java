package it.nesea.joboffer.common;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix="security")
public class SecurityConfig {

    private Map<String, List<String>> users;
    private Map<String, List<String>> authUrlList;
    private List<String> freepaths;
}
