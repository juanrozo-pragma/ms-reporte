package com.reto.reactivo.infrastructure.config;

import com.reto.reactivo.domain.port.out.CapacidadClientPort;
import com.reto.reactivo.infrastructure.dto.CapacidadResumenDto;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class CapacidadWebClientAdapter implements CapacidadClientPort {

    private final WebClient capacidadWebClient;
    private static final Logger log = LoggerFactory.getLogger(CapacidadWebClientAdapter.class);

    // DTO interno para mapear respuesta paginada de ms-capacidad
    private static class PagedCapacidadResponse {
        private List<CapacidadResumenDto> content;
        public List<CapacidadResumenDto> getContent() { return content; }
        public void setContent(List<CapacidadResumenDto> content) { this.content = content; }
    }

    @Override
    public Flux<CapacidadResumenDto> obtenerCapacidadesConTecnologias(Set<Long> capacidadIds) {
        if (capacidadIds == null || capacidadIds.isEmpty()) return Flux.empty();

        String idsParam = capacidadIds.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(","));

        return capacidadWebClient.get()
                .uri("/capacidades/by-ids?ids=" + idsParam)
                .retrieve()
                .bodyToMono(PagedCapacidadResponse.class)
                .flatMapMany(resp -> resp.getContent() == null
                        ? Flux.empty() : Flux.fromIterable(resp.getContent()))
                .doOnNext(c -> log.info("Capacidad recibida: {}", c.getNombre()))
                .onErrorResume(e -> {
                    log.error("Error consultando capacidades: {}", e.getMessage());
                    return Flux.empty();
                });
    }
}
