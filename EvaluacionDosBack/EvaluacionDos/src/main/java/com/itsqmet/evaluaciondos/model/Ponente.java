package com.itsqmet.evaluaciondos.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ponentes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Ponente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nombre;

    @NotBlank(message = "La especialidad es obligatoria")
    @Column(nullable = false, length = 100)
    private String especialidad;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "Debe ingresar un correo electrónico válido")
    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @NotNull(message = "Los años de experiencia son obligatorios")
    @Min(value = 0, message = "Los años de experiencia no pueden ser negativos")
    @Column(nullable = false)
    private Integer aniosExperiencia;

    @OneToOne(mappedBy = "ponente", cascade = CascadeType.ALL)
    @JsonIgnore
    private PerfilPonente perfilPonente;

    @OneToMany(mappedBy = "ponente")
    @JsonIgnore
    private List<Evento> eventos = new ArrayList<>();
}