package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {

    @Autowired
    private TareaService tareaService;

    // 1. Obtener todas las tareas (GET)
    @GetMapping
    public List<Tarea> listarTodas() {
        return tareaService.obtenerTodas();
    }

    // 2. Obtener una tarea por ID (GET)
    @GetMapping("/{id}")
    public Tarea buscarPorId(@PathVariable Long id) {
        return tareaService.obtenerPorId(id);
    }

    // 3. Crear una nueva tarea (POST)
    @PostMapping
    public Tarea guardar(@RequestBody Tarea tarea) {
        return tareaService.crear(tarea);
    }

    // 4. Actualizar una tarea existente (PUT)
    @PutMapping("/{id}")
    public Tarea modificar(@PathVariable Long id, @RequestBody Tarea tarea) {
        return tareaService.actualizar(id, tarea);
    }

    // 5. Eliminar una tarea (DELETE)
    @DeleteMapping("/{id}")
    public void borrar(@PathVariable Long id) {
        tareaService.eliminar(id);
    }
}