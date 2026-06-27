package com.itsqmet.evaluaciondos.model;

import com.itsqmet.evaluaciondos.model.Patrocinador;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PatrocinadorRepository extends JpaRepository<Patrocinador, Long> {

    List<Patrocinador> findByMontoAporteBetweenOrderByMontoAporteDesc(Double minimo, Double maximo);
}