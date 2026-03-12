package com.reto.reactivo.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CapacidadResumen {
    private Long id;
    private String nombre;
    private Integer cantidadTecnologias;
}
