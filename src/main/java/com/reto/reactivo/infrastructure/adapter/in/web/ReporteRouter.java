package com.reto.reactivo.infrastructure.adapter.in.web;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.web.reactive.function.server.RequestPredicates.accept;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class ReporteRouter {

    @Bean
    public RouterFunction<ServerResponse> reporteRoutes(ReporteHandler handler) {
        return route()
                .POST("/reportes", accept(APPLICATION_JSON), handler::registrarReporte)
                .GET("/reportes/mas-exitoso", accept(APPLICATION_JSON), handler::obtenerMasExitoso)
                .build();
    }
}
