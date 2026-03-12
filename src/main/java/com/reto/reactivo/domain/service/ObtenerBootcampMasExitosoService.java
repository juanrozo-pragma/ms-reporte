package com.reto.reactivo.domain.service;

import com.reto.reactivo.domain.port.in.ObtenerBootcampMasExitosoUseCase;
import com.reto.reactivo.domain.port.out.CapacidadClientPort;
import com.reto.reactivo.domain.port.out.PersonaClientPort;
import com.reto.reactivo.domain.port.out.ReportePersistencePort;
import com.reto.reactivo.infrastructure.dto.BootcampMasExitosoResponse;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class ObtenerBootcampMasExitosoService implements ObtenerBootcampMasExitosoUseCase {

    private final ReportePersistencePort repository;
    private final PersonaClientPort personaClient;
    private final CapacidadClientPort capacidadClient;

    @Override
    public Mono<BootcampMasExitosoResponse> obtenerMasExitoso() {
        return repository.findTopByOrderByCantidadPersonasInscritasDesc()
                .flatMap(reporte -> {
                    // Construir response base
                    BootcampMasExitosoResponse response = new BootcampMasExitosoResponse();
                    response.setBootcampId(reporte.getBootcampId());
                    response.setNombre(reporte.getNombre());
                    response.setDescripcion(reporte.getDescripcion());
                    response.setFechaLanzamiento(reporte.getFechaLanzamiento());
                    response.setDuracion(reporte.getDuracion());
                    response.setCantidadPersonasInscritas(reporte.getCantidadPersonasInscritas());

                    // Obtener IDs de capacidades desde el reporte embebido
                    Set<Long> capacidadIds = reporte.getCapacidades().stream()
                            .map(c -> c.getId())
                            .collect(Collectors.toSet());

                    // Llamadas paralelas a ms-persona y ms-capacidad
                    Mono<Void> personasMono = personaClient
                            .obtenerPersonasPorBootcampId(reporte.getBootcampId())
                            .collectList()
                            .doOnNext(response::setPersonasInscritas)
                            .then();

                    Mono<Void> capacidadesMono = capacidadClient
                            .obtenerCapacidadesConTecnologias(capacidadIds)
                            .collectList()
                            .doOnNext(response::setCapacidades)
                            .then();

                    // Ejecutar ambas llamadas en paralelo y retornar response enriquecido
                    return Mono.when(personasMono, capacidadesMono)
                            .thenReturn(response);
                });
    }
}
