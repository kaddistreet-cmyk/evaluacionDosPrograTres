package com.itsqmet.evaluaciondos.service;

import com.itsqmet.evaluaciondos.model.Evento;
import com.itsqmet.evaluaciondos.model.EventoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EventoService {

    @Autowired
    private EventoRepository eventoRepository;

    public List<Evento> obtenerTodo() {
        return eventoRepository.findAll();
    }

    public Optional<Evento> buscarPorId(Long id) {
        return eventoRepository.findById(id);
    }

    public Evento crearEvento(Evento evento) {
        return eventoRepository.save(evento);
    }

    public boolean eliminar(Long id) {
        if (eventoRepository.existsById(id)) {
            eventoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<Evento> actualizar(Long id, Evento eventoActualizado) {
        return eventoRepository.findById(id).map(evento -> {
            evento.setNombre(eventoActualizado.getNombre());
            evento.setTipo(eventoActualizado.getTipo());
            evento.setFecha(eventoActualizado.getFecha());
            evento.setCapacidad(eventoActualizado.getCapacidad());
            evento.setPonente(eventoActualizado.getPonente());
            evento.setPatrocinadores(eventoActualizado.getPatrocinadores());
            return eventoRepository.save(evento);
        });
    }

    public List<Evento> buscarPorTipo(String tipo) {
        return eventoRepository.findByTipoIgnoreCaseOrderByNombreAsc(tipo);
    }

    public List<Evento> buscarPorCapacidadYPonente(Integer capacidad, Long ponenteId) {
        return eventoRepository.findByCapacidadGreaterThanEqualAndPonenteId(capacidad, ponenteId);
    }

    public List<Evento> buscarPorPonenteOrdenFecha(Long ponenteId) {
        return eventoRepository.findByPonenteIdOrderByFechaDesc(ponenteId);
    }
}