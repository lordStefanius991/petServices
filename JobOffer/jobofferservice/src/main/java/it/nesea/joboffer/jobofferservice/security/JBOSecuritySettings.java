package it.nesea.joboffer.jobofferservice.security;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;

@ConditionalOnProperty(name = "security.enabled", havingValue = "true")
@Slf4j
@Configuration
@EnableWebSecurity
@Import(SecurityAutoConfiguration.class)
public class JBOSecuritySettings extends WebSecurityConfigurerAdapter {



}
