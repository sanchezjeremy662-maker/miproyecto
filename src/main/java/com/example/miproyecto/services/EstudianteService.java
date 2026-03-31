package com.example.miproyecto.services;

import com.example.miproyecto.model.Estudiante;
import com.example.miproyecto.repositorio.EstudianteRepository;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudianteService {

    private final EstudianteRepository repository;
    private String nombre;

    public EstudianteService(EstudianteRepository repositorio) {
        this.repository = repositorio;
    }

    //Guardar informacion
    public void save(Estudiante alumno) {
        //Reglas de validación para los datos guardar
        repository.saveStudent(alumno);
    }

    //Obtener todos los datos guardados
    public List<Estudiante> getEstudiante() {
        return repository.getStudents();
    }

    public void deleteStudent(String nombre) {

    repository.eliminar(nombre);
    }

    public void actualizar(Integer id, Estudiante estudiante){
        Estudiante existente=repository.buscaporid(estudiante.getId(id));
        if (existente==null){
            System.out.println("Estudiante no encontrado");
            return;



        }
    }


}
