package com.reto.reactivo.infrastructure.dto;

import lombok.Data;

import java.util.List;

@Data
public class CapacidadResumenDto {
    private Long id;
    private String nombre;
    private List<TecnologiaSimpleDto> tecnologias;
}
