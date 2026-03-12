package com.reto.reactivo.infrastructure.adapter.in.web;

import com.reto.reactivo.domain.model.ReporteBootcamp;
import com.reto.reactivo.domain.port.in.ObtenerBootcampMasExitosoUseCase;
import com.reto.reactivo.domain.port.in.RegistrarReporteUseCase;
import com.reto.reactivo.infrastructure.dto.ReporteBootcampRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class ReporteHandler {

    private final RegistrarReporteUseCase registrarUseCase;
    private final ObtenerBootcampMasExitosoUseCase masExitosoUseCase;

    public Mono<ServerResponse> registrarReporte(ServerRequest request) {
        return request.bodyToMono(ReporteBootcampRequest.class)
                .map(req -> ReporteBootcamp.builder()
                        .bootcampId(req.getBootcampId())
                        .nombre(req.getNombre())
                        .descripcion(req.getDescripcion())
                        .fechaLanzamiento(req.getFechaLanzamiento())
                        .duracion(req.getDuracion())
                        .cantidadCapacidades(req.getCantidadCapacidades())
                        .cantidadTecnologias(req.getCantidadTecnologias())
                        .build())
                .flatMap(registrarUseCase::registrar)
                .then(ServerResponse.ok().build());
    }

    public Mono<ServerResponse> obtenerMasExitoso(ServerRequest request) {
        return masExitosoUseCase.obtenerMasExitoso()
                .flatMap(response -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(response));
    }
}
