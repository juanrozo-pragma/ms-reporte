package com.reto.reactivo.domain.port.out;

import com.reto.reactivo.infrastructure.dto.CapacidadResumenDto;
import reactor.core.publisher.Flux;

import java.util.Set;

public interface CapacidadClientPort {
    Flux<CapacidadResumenDto> obtenerCapacidadesConTecnologias(Set<Long> capacidadIds);
}
