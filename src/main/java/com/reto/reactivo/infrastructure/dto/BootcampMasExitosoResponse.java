package com.reto.reactivo.infrastructure.dto;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class BootcampMasExitosoResponse {
    private Long bootcampId;
    private String nombre;
    private String descripcion;
    private LocalDate fechaLanzamiento;
    private Integer duracion;
    private Integer cantidadPersonasInscritas;

    private List<PersonaInscritaDto> personasInscritas;
    private List<CapacidadResumenDto> capacidades;
}
