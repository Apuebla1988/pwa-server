package com.puebla.compras.controller;

import com.puebla.compras.clases.Tarea;
import com.puebla.compras.repository.TareaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tareas")
@CrossOrigin("*")
public class TareaController {

    private final TareaRepository tareaRepository;

    @Autowired
    public TareaController(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    @PostMapping()
    public Tarea guardarProducto(@RequestBody Tarea tarea) {
        return tareaRepository.save(tarea);
    }

    @GetMapping()
    public List<Tarea> obtenerTodosLosProductos() {
        return tareaRepository.findAll();
    }

    @DeleteMapping("/{id}")
    public void eliminarProducto(@PathVariable Long id) {
        tareaRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tarea> actualizarEstadoTarea(@PathVariable Long id, @RequestBody Tarea tareaActualizada) {
        return (ResponseEntity<Tarea>) tareaRepository.findById(id)
                .map(tarea -> {
                    tarea.setEstado(tareaActualizada.getEstado());
                    if ("terminado".equals(tarea.getEstado())) {
                        tareaRepository.deleteById(id);
                        return ResponseEntity.noContent().build(); // Retorna un 204 No Content sin cuerpo
                    } else {
                        Tarea tareaGuardada = tareaRepository.save(tarea);
                        return ResponseEntity.ok(tareaGuardada); // Retorna la tarea actualizada
                    }
                })
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));
    }

}
