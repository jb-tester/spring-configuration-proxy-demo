package com.mytests.spring.springconfigurationproxydemo.temp;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class AppConfig2 {

    @Bean
    Repository repository() {
        return new Repository();
    }

    // incorrect for non-proxied configuration class:
    @Bean
    Service invalidService() {
        return new Service(repository());
    }

    // correct syntax:
    @Bean
    Service correctService(Repository repository) {
        return new Service(repository);
    }
}


