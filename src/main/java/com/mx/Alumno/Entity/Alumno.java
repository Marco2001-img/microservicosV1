package com.mx.Alumno.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;



/*Lombok: Es un poryecto que ayuda a escribir algunos metodos del codigo
 * facilitando la progrmacion, usando anotaciones como @getter, @setter pra
 * crear los emtodos grt y set o @NoArgsConstructor @AllArgsConstructor para
 * generar los constuctores o @Data que contiene los metodos abteriores
 * 
 */


@Entity
@Table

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
	
	public Alumno() {
		
	}

	public Alumno(int matricula, String nombre, String aPaterno, String aMaterno, int edad, int grado, int escuela) {
		super();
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
