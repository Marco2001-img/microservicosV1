package com.escuela.escuela.DTO;

import jakarta.persistence.Column;
import jakarta.persistence.Id;

public class Alumno {
    @Id
	private int matricula;
	private String nombre;
	@Column(name ="APP", columnDefinition = "NVARCHAR2(100)")
	private String aPaterno;
	@Column(name ="APM", columnDefinition = "NVARCHAR2(100)")
	private String aMaterno;
	private int edad;
	private int grado;
	private int escuela;


    public Alumno() {}


    public Alumno(int matricula, String nombre, String aPaterno, String aMaterno, int edad, int grado, int escuela) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.aPaterno = aPaterno;
        this.aMaterno = aMaterno;
        this.edad = edad;
        this.grado = grado;
        this.escuela = escuela;
    }


    public int getMatricula() {
        return matricula;
    }


    public void setMatricula(int matricula) {
        this.matricula = matricula;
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


    public int getEdad() {
        return edad;
    }


    public void setEdad(int edad) {
        this.edad = edad;
    }


    public int getGrado() {
        return grado;
    }


    public void setGrado(int grado) {
        this.grado = grado;
    }


    public int getEscuela() {
        return escuela;
    }


    public void setEscuela(int escuela) {
        this.escuela = escuela;
    }


    @Override
    public String toString() {
        return "Alumno [matricula=" + matricula + ", nombre=" + nombre + ", aPaterno=" + aPaterno + ", aMaterno="
                + aMaterno + ", edad=" + edad + ", grado=" + grado + ", escuela=" + escuela + "]";
    }

    
}
