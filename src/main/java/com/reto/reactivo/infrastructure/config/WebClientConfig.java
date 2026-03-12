package com.reto.reactivo.infrastructure.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Value("${ms.persona.url:http://localhost:8084}")
    private String personaBaseUrl;

    @Value("${ms.capacidad.url:http://localhost:8081}")
    private String capacidadBaseUrl;

    @Bean
    public WebClient personaWebClient() {
        return WebClient.builder().baseUrl(personaBaseUrl).build();
    }

    @Bean
    public WebClient capacidadWebClient() {
        return WebClient.builder().baseUrl(capacidadBaseUrl).build();
    }
}
