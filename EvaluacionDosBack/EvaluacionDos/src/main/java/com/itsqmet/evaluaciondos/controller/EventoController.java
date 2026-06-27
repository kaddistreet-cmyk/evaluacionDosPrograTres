package com.itsqmet.evaluaciondos.controller;

import com.itsqmet.evaluaciondos.model.Evento;
import com.itsqmet.evaluaciondos.service.EventoService;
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
@RequestMapping("/api/eventos")
@CrossOrigin("*")
public class EventoController {

    @Autowired
    private EventoService eventoService;

    @GetMapping
    public ResponseEntity<List<Evento>> obtenerTodos() {
        return ResponseEntity.ok(eventoService.obtenerTodo());
    }

    @GetMapping("/tipo")
    public ResponseEntity<List<Evento>> buscarPorTipo(@RequestParam String tipo) {
        return ResponseEntity.ok(eventoService.buscarPorTipo(tipo));
    }

    @GetMapping("/capacidad-ponente")
    public ResponseEntity<List<Evento>> buscarPorCapacidadYPonente(
            @RequestParam Integer capacidad,
            @RequestParam Long ponenteId
    ) {
        return ResponseEntity.ok(eventoService.buscarPorCapacidadYPonente(capacidad, ponenteId));
    }

    @GetMapping("/ponente")
    public ResponseEntity<List<Evento>> buscarPorPonenteOrdenFecha(@RequestParam Long ponenteId) {
        return ResponseEntity.ok(eventoService.buscarPorPonenteOrdenFecha(ponenteId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        return eventoService.buscarPorId(id)
                .map(evento -> ResponseEntity.ok((Object) evento))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Evento con id " + id + " no encontrado")));
    }

    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody Evento evento, BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(obtenerErrores(result));
        }

        Evento nuevo = eventoService.crearEvento(evento);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @Valid @RequestBody Evento evento, BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(obtenerErrores(result));
        }

        return eventoService.actualizar(id, evento)
                .map(actualizado -> ResponseEntity.ok((Object) actualizado))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Evento con id " + id + " no encontrado")));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        if (eventoService.eliminar(id)) {
            return ResponseEntity.ok(Map.of("mensaje", "Evento eliminado correctamente"));
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Evento con id " + id + " no encontrado"));
    }

    private Map<String, String> obtenerErrores(BindingResult result) {
        Map<String, String> errores = new HashMap<>();
        result.getFieldErrors().forEach(error ->
                errores.put(error.getField(), error.getDefaultMessage())
        );
        return errores;
    }
}