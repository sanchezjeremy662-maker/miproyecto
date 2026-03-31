package com.example.miproyecto.model;

public class Curso {

    private String nombre;
    private int duracionMeses;
    private String profesor;

    public Curso() {
    }

    public Curso(String nombre, int duracionMeses, String profesor) {
        this.nombre = nombre;
        this.duracionMeses = duracionMeses;
        this.profesor = profesor;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDuracionMeses() {
        return duracionMeses;
    }

    public String getProfesor() {
        return profesor;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDuracionMeses(int duracionMeses) {
        this.duracionMeses = duracionMeses;
    }

    public void setProfesor(String profesor) {
        this.profesor = profesor;
    }

}
