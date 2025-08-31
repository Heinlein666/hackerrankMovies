package com.example.hackerrankMovies.client;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

/**
 * Configuration class for HTTP clients.
 * Central place to configure RestTemplate, timeouts, interceptors, etc.
 */
@Configuration
public class HttpClientConfig {

    @Bean
    public RestTemplate restTemplate() {
        // Example: set timeouts
        HttpComponentsClientHttpRequestFactory factory = new HttpComponentsClientHttpRequestFactory();
        factory.setConnectTimeout(5000);  // 5s connect timeout
        factory.setReadTimeout(5000);     // 5s read timeout
        return new RestTemplate(factory);
    }
}
