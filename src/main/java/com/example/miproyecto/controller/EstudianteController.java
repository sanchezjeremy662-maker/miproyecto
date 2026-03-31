package com.example.miproyecto.controller;

import com.example.miproyecto.model.Estudiante;
import com.example.miproyecto.services.EstudianteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estudiantes")
public class EstudianteController {

    private final EstudianteService service;

    public EstudianteController(EstudianteService servicio) {
        this.service = servicio;
    }

    @PostMapping
    public void save(@RequestBody Estudiante estudiante) {
        service.save(estudiante);
    }

    @GetMapping
    public List<Estudiante> getStudent() {
        return service.getEstudiante();
    }

    @DeleteMapping("/{nombre}")
    public void delete(@PathVariable String nombre){
        service.deleteStudent(nombre);
    }
}
