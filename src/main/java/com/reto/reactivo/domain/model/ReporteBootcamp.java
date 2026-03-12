package com.reto.reactivo.domain.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "reportes_bootcamp")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReporteBootcamp {

    @Id
    private String id;  // ObjectId como String

    private Long bootcampId;
    private String nombre;
    private String descripcion;
    private LocalDate fechaLanzamiento;
    private Integer duracion;

    private Integer cantidadCapacidades;
    private Integer cantidadTecnologias;
    private Integer cantidadPersonasInscritas = 0;  // inicial 0, se actualiza después

    private List<CapacidadResumen> capacidades = new ArrayList<>();  // opcional: resumen embebido

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Constructor con validaciones básicas
    public ReporteBootcamp(Long bootcampId, String nombre, String descripcion, LocalDate fechaLanzamiento,
                           Integer duracion, Integer cantidadCapacidades, Integer cantidadTecnologias) {
        this.bootcampId = bootcampId;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fechaLanzamiento = fechaLanzamiento;
        this.duracion = duracion;
        this.cantidadCapacidades = cantidadCapacidades;
        this.cantidadTecnologias = cantidadTecnologias;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
}
