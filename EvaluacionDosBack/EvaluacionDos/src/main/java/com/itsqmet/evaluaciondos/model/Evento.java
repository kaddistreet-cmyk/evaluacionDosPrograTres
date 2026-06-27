package com.itsqmet.evaluaciondos.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "eventos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Evento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre del evento es obligatorio")
    @Size(min = 5, max = 150, message = "El nombre debe tener entre 5 y 150 caracteres")
    @Column(nullable = false, length = 150)
    private String nombre;

    @NotBlank(message = "El tipo de evento es obligatorio")
    @Column(nullable = false, length = 50)
    private String tipo;

    @NotBlank(message = "La fecha es obligatoria")
    @Column(nullable = false, length = 20)
    private String fecha;

    @NotNull(message = "La capacidad es obligatoria")
    @Min(value = 1, message = "La capacidad debe ser mayor a 0")
    @Column(nullable = false)
    private Integer capacidad;

    @NotNull(message = "El ponente es obligatorio")
    @ManyToOne
    @JoinColumn(name = "ponente_id", nullable = false)
    private Ponente ponente;

    @ManyToMany
    @JoinTable(
            name = "evento_patrocinador",
            joinColumns = @JoinColumn(name = "evento_id"),
            inverseJoinColumns = @JoinColumn(name = "patrocinador_id"),
            uniqueConstraints = {
                    @UniqueConstraint(columnNames = {"evento_id", "patrocinador_id"})
            }
    )
    private List<Patrocinador> patrocinadores = new ArrayList<>();
}