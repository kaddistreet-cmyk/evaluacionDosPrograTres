package com.itsqmet.evaluaciondos.service;

import com.itsqmet.evaluaciondos.model.Ponente;
import com.itsqmet.evaluaciondos.model.PonenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PonenteService {

    @Autowired
    private PonenteRepository ponenteRepository;

    public List<Ponente> obtenerTodo() {
        return ponenteRepository.findAll();
    }

    public Optional<Ponente> buscarPorId(Long id) {
        return ponenteRepository.findById(id);
    }

    public Ponente crearPonente(Ponente ponente) {
        return ponenteRepository.save(ponente);
    }

    public boolean eliminar(Long id) {
        if (ponenteRepository.existsById(id)) {
            ponenteRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<Ponente> actualizar(Long id, Ponente ponenteActualizado) {
        return ponenteRepository.findById(id).map(ponente -> {
            ponente.setNombre(ponenteActualizado.getNombre());
            ponente.setEspecialidad(ponenteActualizado.getEspecialidad());
            ponente.setEmail(ponenteActualizado.getEmail());
            ponente.setAniosExperiencia(ponenteActualizado.getAniosExperiencia());
            return ponenteRepository.save(ponente);
        });
    }

    public List<Ponente> buscarPorEspecialidad(String especialidad) {
        return ponenteRepository.findByEspecialidadContainingIgnoreCase(especialidad);
    }
}