package com.example.Order_Service.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

/**
 * Configuration class for RestTemplate bean with client-side load balancing.
 * 
 * <p>This configuration enables RestTemplate to resolve service names registered in Eureka
 * via the {@code @LoadBalanced} annotation, allowing for efficient service-to-service communication
 * within the microservices architecture.</p>
 * 
 * <p><b>Usage:</b> Inject the RestTemplate bean wherever HTTP calls to other microservices
 * are required, ensuring requests are load balanced among service instances.</p>
 * 
 * <p><b>Swagger:</b> Although this configuration class itself is not an API endpoint,
 * it supports internal service communication necessary for API operations.</p>
 * 
 * @see org.springframework.web.client.RestTemplate
 * @see org.springframework.cloud.client.loadbalancer.LoadBalanced
 */
@Configuration
public class RestTemplateConfig {

    /**
     * Defines a {@link RestTemplate} bean with client-side load balancing enabled.
     *
     * @return a {@link RestTemplate} instance configured with {@link LoadBalanced}
     */
    @Bean
    @LoadBalanced
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

}
