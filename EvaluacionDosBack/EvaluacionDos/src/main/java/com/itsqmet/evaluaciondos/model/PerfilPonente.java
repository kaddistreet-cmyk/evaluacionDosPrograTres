package com.itsqmet.evaluaciondos.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "perfiles_ponentes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PerfilPonente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(max = 500, message = "La biografía no puede superar los 500 caracteres")
    @Column(length = 500)
    private String biografia;

    @Size(max = 255, message = "El enlace de LinkedIn no puede superar los 255 caracteres")
    @Column(length = 255)
    private String linkedin;

    @Size(max = 255, message = "La página web no puede superar los 255 caracteres")
    @Column(length = 255)
    private String paginaWeb;

    @OneToOne
    @JoinColumn(name = "ponente_id", nullable = false, unique = true)
    private Ponente ponente;
}