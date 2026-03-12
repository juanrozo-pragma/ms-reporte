package com.reto.reactivo.domain.service;

import com.reto.reactivo.domain.model.ReporteBootcamp;
import com.reto.reactivo.domain.port.in.RegistrarReporteUseCase;
import com.reto.reactivo.domain.port.out.ReportePersistencePort;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class RegistrarReporteService implements RegistrarReporteUseCase {

    private final ReportePersistencePort repository;

    @Override
    public Mono<ReporteBootcamp> registrar(ReporteBootcamp reporte) {
        // Aquí podrías agregar lógica adicional (validaciones, cálculos, etc.)
        return repository.save(reporte);
    }
}
