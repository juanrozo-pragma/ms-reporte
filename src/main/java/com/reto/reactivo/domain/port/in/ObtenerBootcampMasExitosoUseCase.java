package com.reto.reactivo.domain.port.in;

import com.reto.reactivo.infrastructure.dto.BootcampMasExitosoResponse;
import reactor.core.publisher.Mono;

public interface ObtenerBootcampMasExitosoUseCase {
    Mono<BootcampMasExitosoResponse> obtenerMasExitoso();
}
