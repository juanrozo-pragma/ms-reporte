package com.reto.reactivo.domain.service;

import com.reto.reactivo.domain.model.ReporteBootcamp;
import com.reto.reactivo.domain.port.out.ReportePersistencePort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.LocalDate;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class RegistrarReporteServiceTest {

    private ReportePersistencePort repository;
    private RegistrarReporteService service;

    @BeforeEach
    void setUp() {
        repository = Mockito.mock(ReportePersistencePort.class);
        service = new RegistrarReporteService(repository);
    }

    @Test
    void registrar_debeRetornarReporteGuardado() {
        ReporteBootcamp reporte = ReporteBootcamp.builder()
                .bootcampId(1L)
                .nombre("Bootcamp Java")
                .descripcion("Desc")
                .fechaLanzamiento(LocalDate.now())
                .duracion(10)
                .cantidadCapacidades(2)
                .cantidadTecnologias(3)
                .build();

        when(repository.save(any(ReporteBootcamp.class))).thenReturn(Mono.just(reporte));

        Mono<ReporteBootcamp> resultado = service.registrar(reporte);

        StepVerifier.create(resultado)
                .expectNext(reporte)
                .verifyComplete();

        verify(repository, times(1)).save(reporte);
    }
}