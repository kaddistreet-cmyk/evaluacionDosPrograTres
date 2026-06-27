package com.itsqmet.evaluaciondos.controller;

import com.itsqmet.evaluaciondos.model.Patrocinador;
import com.itsqmet.evaluaciondos.service.PatrocinadorService;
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
@RequestMapping("/api/patrocinadores")
@CrossOrigin("*")
public class PatrocinadorController {

    @Autowired
    private PatrocinadorService patrocinadorService;

    @GetMapping
    public ResponseEntity<List<Patrocinador>> obtenerTodos() {
        return ResponseEntity.ok(patrocinadorService.obtenerTodo());
    }

    @GetMapping("/monto-rango")
    public ResponseEntity<List<Patrocinador>> buscarPorMonto(
            @RequestParam Double minimo,
            @RequestParam Double maximo
    ) {
        return ResponseEntity.ok(patrocinadorService.buscarPorMonto(minimo, maximo));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        return patrocinadorService.buscarPorId(id)
                .map(patrocinador -> ResponseEntity.ok((Object) patrocinador))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Patrocinador con id " + id + " no encontrado")));
    }

    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody Patrocinador patrocinador, BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(obtenerErrores(result));
        }

        Patrocinador nuevo = patrocinadorService.crearPatrocinador(patrocinador);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @Valid @RequestBody Patrocinador patrocinador, BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(obtenerErrores(result));
        }

        return patrocinadorService.actualizar(id, patrocinador)
                .map(actualizado -> ResponseEntity.ok((Object) actualizado))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Patrocinador con id " + id + " no encontrado")));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        if (patrocinadorService.eliminar(id)) {
            return ResponseEntity.ok(Map.of("mensaje", "Patrocinador eliminado correctamente"));
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Patrocinador con id " + id + " no encontrado"));
    }

    private Map<String, String> obtenerErrores(BindingResult result) {
        Map<String, String> errores = new HashMap<>();
        result.getFieldErrors().forEach(error ->
                errores.put(error.getField(), error.getDefaultMessage())
        );
        return errores;
    }
}