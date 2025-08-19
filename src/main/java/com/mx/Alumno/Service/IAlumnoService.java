package com.mx.Alumno.Service;

import java.util.List;

import com.mx.Alumno.Entity.Alumno;

public interface IAlumnoService {
	
	public List<Alumno> listar();
	public void guardar(Alumno alumno);
	public void editar(Alumno alumno);
	public void eliminar(int matricula);
	public Alumno buscar(int matricula);
	

}
