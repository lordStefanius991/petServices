package it.nesea.joboffer.jobofferservice.configuration;

import it.nesea.joboffer.jobofferservice.filter.CustomCORSFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;

@Configuration
public class FilterConfig {

    @Bean
    public FilterRegistrationBean<CustomCORSFilter> parixCorsFilter(){
        FilterRegistrationBean<CustomCORSFilter> registrationBean
                = new FilterRegistrationBean<>();

        registrationBean.setFilter(new CustomCORSFilter());
        registrationBean.setOrder(Ordered.HIGHEST_PRECEDENCE + 6);
        registrationBean.addUrlPatterns("/*");

        return registrationBean;
    }
}
