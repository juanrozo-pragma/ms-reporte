package com.reto.reactivo.domain.port.in;

import com.reto.reactivo.domain.model.ReporteBootcamp;
import reactor.core.publisher.Mono;

public interface RegistrarReporteUseCase {
    Mono<ReporteBootcamp> registrar(ReporteBootcamp reporte);
}
