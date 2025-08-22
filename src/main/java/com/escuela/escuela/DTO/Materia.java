package com.escuela.escuela.DTO;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class Materia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idMateria;
    private String nombre;
    private int escuela;
    private String grado;


    public Materia() {}


    public Materia(int idMateria, String nombre, int escuela, String grado) {
        this.idMateria = idMateria;
        this.nombre = nombre;
        this.escuela = escuela;
        this.grado = grado;
    }


    public int getIdMateria() {
        return idMateria;
    }


    public void setIdMateria(int idMateria) {
        this.idMateria = idMateria;
    }


    public String getNombre() {
        return nombre;
    }


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    public int getEscuela() {
        return escuela;
    }


    public void setEscuela(int escuela) {
        this.escuela = escuela;
    }


    public String getGrado() {
        return grado;
    }


    public void setGrado(String grado) {
        this.grado = grado;
    }


    @Override
    public String toString() {
        return "Materia [idMateria=" + idMateria + ", nombre=" + nombre + ", escuela=" + escuela + ", grado=" + grado
                + "]";
    }

    
}
