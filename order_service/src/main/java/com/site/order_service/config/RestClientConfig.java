package com.site.order_service.config;


import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    // Plain builder for Eureka's own HTTP communication
    @Bean
    @Primary
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    public RestClient.Builder restClientBuilder() {
        return RestClient.builder();
    }

    // Load-balanced builder for our service-to-service calls
    @Bean
    @LoadBalanced
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    public RestClient.Builder loadBalancedRestClientBuilder() {
        return RestClient.builder();
    }

    // RestClient that discovers Customer Service through Eureka
    @Bean
    public RestClient customerRestClient(
            @LoadBalanced RestClient.Builder builder) {

        return builder
                .baseUrl("http://CUSTOMER-SERVICE")
                .build();
    }
}
