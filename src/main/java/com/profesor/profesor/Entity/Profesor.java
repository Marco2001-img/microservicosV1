package com.profesor.profesor.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table

public class Profesor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idProfesor;
    private String nombre;
    private String aPaterno;
    private String aMaterno;
    private long contacto;
    private int escuela;
    private int materia;

    public Profesor() {}

    public Profesor(int idProfesor, String nombre, String aPaterno, String aMaterno, long contacto, int escuela,
            int materia) {
        this.idProfesor = idProfesor;
        this.nombre = nombre;
        this.aPaterno = aPaterno;
        this.aMaterno = aMaterno;
        this.contacto = contacto;
        this.escuela = escuela;
        this.materia = materia;
    }

    public int getIdProfesor() {
        return idProfesor;
    }

    public void setIdProfesor(int idProfesor) {
        this.idProfesor = idProfesor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getaPaterno() {
        return aPaterno;
    }

    public void setaPaterno(String aPaterno) {
        this.aPaterno = aPaterno;
    }

    public String getaMaterno() {
        return aMaterno;
    }

    public void setaMaterno(String aMaterno) {
        this.aMaterno = aMaterno;
    }

    public long getContacto() {
        return contacto;
    }

    public void setContacto(long contacto) {
        this.contacto = contacto;
    }

    public int getEscuela() {
        return escuela;
    }

    public void setEscuela(int escuela) {
        this.escuela = escuela;
    }

    public int getMateria() {
        return materia;
    }

    public void setMateria(int materia) {
        this.materia = materia;
    }

    @Override
    public String toString() {
        return "Profesor [idProfesor=" + idProfesor + ", nombre=" + nombre + ", aPaterno=" + aPaterno + ", aMaterno="
                + aMaterno + ", contacto=" + contacto + ", escuela=" + escuela + ", materia=" + materia + "]";
    }

    

}
