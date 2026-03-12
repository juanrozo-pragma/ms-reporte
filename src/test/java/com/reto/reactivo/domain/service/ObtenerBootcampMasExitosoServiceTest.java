package com.reto.reactivo.domain.service;

import com.reto.reactivo.domain.model.CapacidadResumen;
import com.reto.reactivo.domain.model.ReporteBootcamp;
import com.reto.reactivo.domain.port.out.CapacidadClientPort;
import com.reto.reactivo.domain.port.out.PersonaClientPort;
import com.reto.reactivo.domain.port.out.ReportePersistencePort;
import com.reto.reactivo.infrastructure.dto.BootcampMasExitosoResponse;
import com.reto.reactivo.infrastructure.dto.CapacidadResumenDto;
import com.reto.reactivo.infrastructure.dto.PersonaInscritaDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class ObtenerBootcampMasExitosoServiceTest {
    private ReportePersistencePort repository;
    private PersonaClientPort personaClient;
    private CapacidadClientPort capacidadClient;
    private ObtenerBootcampMasExitosoService service;

    @BeforeEach
    void setUp() {
        repository = Mockito.mock(ReportePersistencePort.class);
        personaClient = Mockito.mock(PersonaClientPort.class);
        capacidadClient = Mockito.mock(CapacidadClientPort.class);
        service = new ObtenerBootcampMasExitosoService(repository, personaClient, capacidadClient);
    }

    @Test
    void obtenerMasExitoso_debeRetornarResponseEnriquecido() {
        CapacidadResumen capacidadResumen = CapacidadResumen.builder().id(1L).nombre("Capacidad 1").cantidadTecnologias(2).build();
        ReporteBootcamp reporte = ReporteBootcamp.builder()
                .bootcampId(1L)
                .nombre("Bootcamp Java")
                .descripcion("Desc")
                .fechaLanzamiento(LocalDate.now())
                .duracion(10)
                .cantidadCapacidades(1)
                .cantidadTecnologias(2)
                .cantidadPersonasInscritas(5)
                .capacidades(List.of(capacidadResumen))
                .build();

        PersonaInscritaDto persona = new PersonaInscritaDto();
        persona.setNombre("Juan");
        persona.setCorreo("juan@mail.com");
        CapacidadResumenDto capacidadDto = new CapacidadResumenDto();
        capacidadDto.setId(1L);
        capacidadDto.setNombre("Capacidad 1");
        capacidadDto.setTecnologias(Collections.emptyList());

        when(repository.findTopByOrderByCantidadPersonasInscritasDesc()).thenReturn(Mono.just(reporte));
        when(personaClient.obtenerPersonasPorBootcampId(1L)).thenReturn(Flux.just(persona));
        when(capacidadClient.obtenerCapacidadesConTecnologias(Set.of(1L))).thenReturn(Flux.just(capacidadDto));

        Mono<BootcampMasExitosoResponse> resultado = service.obtenerMasExitoso();

        StepVerifier.create(resultado)
                .assertNext(response -> {
                    assertEquals(1L, response.getBootcampId());
                    assertEquals("Bootcamp Java", response.getNombre());
                    assertEquals(1, response.getPersonasInscritas().size());
                    assertEquals(1, response.getCapacidades().size());
                })
                .verifyComplete();

        verify(repository, times(1)).findTopByOrderByCantidadPersonasInscritasDesc();
        verify(personaClient, times(1)).obtenerPersonasPorBootcampId(1L);
        verify(capacidadClient, times(1)).obtenerCapacidadesConTecnologias(Set.of(1L));
    }
}