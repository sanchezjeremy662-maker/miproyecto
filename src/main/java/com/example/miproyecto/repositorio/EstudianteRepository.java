package com.example.miproyecto.repositorio;
import com.example.miproyecto.model.Estudiante;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EstudianteRepository {

    private List<Estudiante> listaStudent = new ArrayList<>();

    public void saveStudent(Estudiante estudiante) {
        listaStudent.add(estudiante);
    }

    public List<Estudiante> getStudents() {
        return listaStudent;
    }

    public void eliminar(String nombre) {
        listaStudent.removeIf(e -> e.getNombre().equals(nombre));
    }

    public void buscaporid(Integer id) {
        for (Estudiante e : listaStudent) {
            Integer id_stu = e.getId();
            if (id_stu == id) {
                return e;
            }
        }
    }
}