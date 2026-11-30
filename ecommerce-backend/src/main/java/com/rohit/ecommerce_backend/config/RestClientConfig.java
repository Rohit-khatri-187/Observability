package com.rohit.ecommerce_backend.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Value("${URLS.NOTIFICATION_SERVICE}")
    private String NOTIFICATION_SERVICE_URL;

    @Bean
    public RestClient notificationRestClient(
            RestClient.Builder builder) {

        return builder
                .baseUrl(NOTIFICATION_SERVICE_URL)
                .build();
    }

}
