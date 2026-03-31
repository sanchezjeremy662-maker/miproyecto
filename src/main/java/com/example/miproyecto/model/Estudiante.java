package com.example.miproyecto.model;

public class Estudiante {
    private Integer id;
    private String nombre;
    private int edad;
    private  String genero;
    private String direccion;
    private  long telefono;
    private  String email;
    private  double nota;

    public Estudiante(){}

    public Estudiante(String nombre, int edad) {
        this.id=id;
        this.nombre = nombre;
        this.edad = edad;
        this.genero = genero;
        this.direccion = direccion;
        this.telefono = telefono;
        this.email = email;
        this.nota = nota;


    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getGenero(){return genero;}

    public String getDireccion(){return  direccion;}

    public long getTelefono(){ return  telefono;}

    public  String getEmail(){return email;}

    public  double getNota(){ return nota;}

    public Integer getId(){return id;}

}
