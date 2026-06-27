package com.itsqmet.evaluaciondos.controller;

import com.itsqmet.evaluaciondos.model.PerfilPonente;
import com.itsqmet.evaluaciondos.service.PerfilPonenteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/perfiles")
@CrossOrigin("*")
public class PerfilPonenteController {

    @Autowired
    private PerfilPonenteService perfilPonenteService;

    @GetMapping
    public ResponseEntity<List<PerfilPonente>> obtenerTodos() {
        return ResponseEntity.ok(perfilPonenteService.obtenerTodo());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        return perfilPonenteService.buscarPorId(id)
                .map(perfil -> ResponseEntity.ok((Object) perfil))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Perfil con id " + id + " no encontrado")));
    }

    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody PerfilPonente perfilPonente, BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(obtenerErrores(result));
        }

        PerfilPonente nuevo = perfilPonenteService.crearPerfil(perfilPonente);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @Valid @RequestBody PerfilPonente perfilPonente, BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(obtenerErrores(result));
        }

        return perfilPonenteService.actualizar(id, perfilPonente)
                .map(actualizado -> ResponseEntity.ok((Object) actualizado))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Perfil con id " + id + " no encontrado")));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        if (perfilPonenteService.eliminar(id)) {
            return ResponseEntity.ok(Map.of("mensaje", "Perfil eliminado correctamente"));
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Perfil con id " + id + " no encontrado"));
    }

    private Map<String, String> obtenerErrores(BindingResult result) {
        Map<String, String> errores = new HashMap<>();
        result.getFieldErrors().forEach(error ->
                errores.put(error.getField(), error.getDefaultMessage())
        );
        return errores;
    }
}