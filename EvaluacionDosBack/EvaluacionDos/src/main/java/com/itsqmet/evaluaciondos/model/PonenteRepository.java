package com.itsqmet.evaluaciondos.model;

import com.itsqmet.evaluaciondos.model.Ponente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PonenteRepository extends JpaRepository<Ponente, Long> {

    List<Ponente> findByEspecialidadContainingIgnoreCase(String especialidad);
}