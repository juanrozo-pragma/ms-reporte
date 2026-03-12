package com.reto.reactivo.domain.service;

import com.reto.reactivo.domain.port.in.ObtenerBootcampMasExitosoUseCase;
import com.reto.reactivo.domain.port.in.RegistrarReporteUseCase;
import com.reto.reactivo.domain.port.out.CapacidadClientPort;
import com.reto.reactivo.domain.port.out.PersonaClientPort;
import com.reto.reactivo.domain.port.out.ReportePersistencePort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DomainServiceConfig {

    @Bean
    public RegistrarReporteUseCase registrarReporteUseCase(ReportePersistencePort repository) {
        return new RegistrarReporteService(repository);
    }

    @Bean
    public ObtenerBootcampMasExitosoUseCase obtenerBootcampMasExitosoUseCase(
            ReportePersistencePort repository,
            PersonaClientPort personaClient,
            CapacidadClientPort capacidadClient) {
        return new ObtenerBootcampMasExitosoService(repository, personaClient, capacidadClient);
    }
}
