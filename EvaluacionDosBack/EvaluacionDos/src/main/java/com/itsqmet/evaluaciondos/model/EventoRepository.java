package com.itsqmet.evaluaciondos.model;
import com.itsqmet.evaluaciondos.model.Evento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventoRepository extends JpaRepository<Evento, Long> {

    List<Evento> findByTipoIgnoreCaseOrderByNombreAsc(String tipo);

    List<Evento> findByCapacidadGreaterThanEqualAndPonenteId(Integer capacidad, Long ponenteId);

    List<Evento> findByPonenteIdOrderByFechaDesc(Long ponenteId);
}