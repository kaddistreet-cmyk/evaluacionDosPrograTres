package com.itsqmet.evaluaciondos.service;

import com.itsqmet.evaluaciondos.model.PerfilPonente;
import com.itsqmet.evaluaciondos.model.PerfilPonenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PerfilPonenteService {

    @Autowired
    private PerfilPonenteRepository perfilPonenteRepository;

    public List<PerfilPonente> obtenerTodo() {
        return perfilPonenteRepository.findAll();
    }

    public Optional<PerfilPonente> buscarPorId(Long id) {
        return perfilPonenteRepository.findById(id);
    }

    public PerfilPonente crearPerfil(PerfilPonente perfilPonente) {
        return perfilPonenteRepository.save(perfilPonente);
    }

    public boolean eliminar(Long id) {
        if (perfilPonenteRepository.existsById(id)) {
            perfilPonenteRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<PerfilPonente> actualizar(Long id, PerfilPonente perfilActualizado) {
        return perfilPonenteRepository.findById(id).map(perfil -> {
            perfil.setBiografia(perfilActualizado.getBiografia());
            perfil.setLinkedin(perfilActualizado.getLinkedin());
            perfil.setPaginaWeb(perfilActualizado.getPaginaWeb());
            perfil.setPonente(perfilActualizado.getPonente());
            return perfilPonenteRepository.save(perfil);
        });
    }
}