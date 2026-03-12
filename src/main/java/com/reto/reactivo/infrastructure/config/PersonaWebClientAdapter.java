package com.reto.reactivo.infrastructure.config;

import com.reto.reactivo.domain.port.out.PersonaClientPort;
import com.reto.reactivo.infrastructure.dto.PersonaInscritaDto;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

@Component
@RequiredArgsConstructor
public class PersonaWebClientAdapter implements PersonaClientPort {

    private final WebClient personaWebClient;
    private static final Logger log = LoggerFactory.getLogger(PersonaWebClientAdapter.class);

    @Override
    public Flux<PersonaInscritaDto> obtenerPersonasPorBootcampId(Long bootcampId) {
        return personaWebClient.get()
                .uri("/personas/bootcamp/{bootcampId}", bootcampId)
                .retrieve()
                .bodyToFlux(PersonaInscritaDto.class)
                .doOnNext(p -> log.info("Persona recibida: {}", p.getNombre()))
                .onErrorResume(e -> {
                    log.error("Error consultando personas para bootcamp {}: {}", bootcampId, e.getMessage());
                    return Flux.empty();
                });
    }
}
