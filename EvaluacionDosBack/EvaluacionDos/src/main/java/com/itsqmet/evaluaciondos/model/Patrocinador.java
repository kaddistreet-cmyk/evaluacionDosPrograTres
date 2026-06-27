package com.itsqmet.evaluaciondos.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "patrocinadores")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Patrocinador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "La empresa es obligatoria")
    @Size(min = 2, max = 100, message = "La empresa debe tener entre 2 y 100 caracteres")
    @Column(nullable = false, length = 100)
    private String empresa;

    @NotBlank(message = "El sector es obligatorio")
    @Column(nullable = false, length = 100)
    private String sector;

    @NotNull(message = "El monto de aporte es obligatorio")
    @Positive(message = "El monto de aporte debe ser mayor a 0")
    @Column(nullable = false)
    private Double montoAporte;

    @ManyToMany(mappedBy = "patrocinadores")
    @JsonIgnore
    private List<Evento> eventos = new ArrayList<>();
}