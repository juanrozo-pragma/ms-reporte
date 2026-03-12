package com.reto.reactivo.domain.service;

import com.reto.reactivo.domain.port.in.ObtenerBootcampMasExitosoUseCase;
import com.reto.reactivo.domain.port.in.RegistrarReporteUseCase;
import com.reto.reactivo.domain.port.out.CapacidadClientPort;
import com.reto.reactivo.domain.port.out.PersonaClientPort;
import com.reto.reactivo.domain.port.out.ReportePersistencePort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

class DomainServiceConfigTest {
    private ReportePersistencePort repository;
    private PersonaClientPort personaClient;
    private CapacidadClientPort capacidadClient;
    private DomainServiceConfig config;

    @BeforeEach
    void setUp() {
        repository = Mockito.mock(ReportePersistencePort.class);
        personaClient = Mockito.mock(PersonaClientPort.class);
        capacidadClient = Mockito.mock(CapacidadClientPort.class);
        config = new DomainServiceConfig();
    }

    @Test
    void registrarReporteUseCaseBeanDebeCrearse() {
        RegistrarReporteUseCase bean = config.registrarReporteUseCase(repository);
        assertNotNull(bean);
        assertInstanceOf(RegistrarReporteService.class, bean);
    }

    @Test
    void obtenerBootcampMasExitosoUseCaseBeanDebeCrearse() {
        ObtenerBootcampMasExitosoUseCase bean = config.obtenerBootcampMasExitosoUseCase(repository, personaClient, capacidadClient);
        assertNotNull(bean);
        assertInstanceOf(ObtenerBootcampMasExitosoService.class, bean);
    }
}