package com.mytests.spring.springconfigurationproxydemo.temp;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class AppConfig2 {

    @Bean
    Repository repository() {
        return new Repository();
    }

    // incorrect for non-proxied class, method call doesn't inject bean, but
    // is treated as a java method call:
    @Bean
    Service invalidService() {
        return new Service(repository());
    }

    // correct syntax: the bean is injected as parameter
    @Bean
    Service correctService(Repository repository) {
        return new Service(repository);
    }
}


