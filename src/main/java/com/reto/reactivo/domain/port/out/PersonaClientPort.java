package com.reto.reactivo.domain.port.out;

import com.reto.reactivo.infrastructure.dto.PersonaInscritaDto;
import reactor.core.publisher.Flux;

public interface PersonaClientPort {
    Flux<PersonaInscritaDto> obtenerPersonasPorBootcampId(Long bootcampId);
}
