package com.reto.reactivo.domain.port.out;

import com.reto.reactivo.domain.model.ReporteBootcamp;
import reactor.core.publisher.Mono;

public interface ReportePersistencePort {
    Mono<ReporteBootcamp> save(ReporteBootcamp reporte);

    Mono<ReporteBootcamp> findTopByOrderByCantidadPersonasInscritasDesc();
}
