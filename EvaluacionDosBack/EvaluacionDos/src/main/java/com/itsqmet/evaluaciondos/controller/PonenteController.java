package com.itsqmet.evaluaciondos.controller;

import com.itsqmet.evaluaciondos.model.Ponente;
import com.itsqmet.evaluaciondos.service.PonenteService;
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
@RequestMapping("/api/ponentes")
@CrossOrigin("*")
public class PonenteController {

    @Autowired
    private PonenteService ponenteService;

    @GetMapping
    public ResponseEntity<List<Ponente>> obtenerTodos() {
        return ResponseEntity.ok(ponenteService.obtenerTodo());
    }

    @GetMapping("/especialidad")
    public ResponseEntity<List<Ponente>> buscarPorEspecialidad(@RequestParam String palabra) {
        return ResponseEntity.ok(ponenteService.buscarPorEspecialidad(palabra));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        return ponenteService.buscarPorId(id)
                .map(ponente -> ResponseEntity.ok((Object) ponente))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Ponente con id " + id + " no encontrado")));
    }

    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody Ponente ponente, BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(obtenerErrores(result));
        }

        Ponente nuevo = ponenteService.crearPonente(ponente);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @Valid @RequestBody Ponente ponente, BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(obtenerErrores(result));
        }

        return ponenteService.actualizar(id, ponente)
                .map(actualizado -> ResponseEntity.ok((Object) actualizado))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Ponente con id " + id + " no encontrado")));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        if (ponenteService.eliminar(id)) {
            return ResponseEntity.ok(Map.of("mensaje", "Ponente eliminado correctamente"));
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Ponente con id " + id + " no encontrado"));
    }

    private Map<String, String> obtenerErrores(BindingResult result) {
        Map<String, String> errores = new HashMap<>();
        result.getFieldErrors().forEach(error ->
                errores.put(error.getField(), error.getDefaultMessage())
        );
        return errores;
    }
}