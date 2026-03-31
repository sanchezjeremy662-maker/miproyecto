package com.example.miproyecto.controller;

import com.example.miproyecto.model.Curso;
import com.example.miproyecto.services.CursoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/cursos")

public class CursoController {
    private final CursoService service;

    public CursoController(CursoService servicio){
        this.service=servicio;
    }
    @PostMapping
    public void save(@RequestBody Curso curso){
        service.save(curso);
    }
    @GetMapping
    public List<Curso>getCursos(){
        return service.getCurso();
    }
    @PatchMapping("/{nombre}")
    public void update(@PathVariable String nombre, @RequestBody Curso curso) {
        service.update(nombre, curso);
    }
    @DeleteMapping("/{nombre}")
    public void delete(@PathVariable String nombre){
      service.delete(nombre);
    }
}
