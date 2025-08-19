package com.mx.Alumno.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.mx.Alumno.Entity.Alumno;
import com.mx.Alumno.Repository.IAlumnoRepository;

@Service
public class Implementacion implements IAlumnoService {
	
	@Autowired
	private IAlumnoRepository dao;

	@Override
	public List<Alumno> listar() {
		
		return dao.findAll(Sort.by(Sort.Direction.ASC, "aPaterno"));
	}

	@Override
	public void guardar(Alumno alumno) {
		dao.save(alumno);
		
	}

	@Override
	public void editar(Alumno alumno) {
		dao.save(alumno);
		
	}

	@Override
	public void eliminar(int matricula) {
		dao.deleteById(matricula);
	}

	@Override
	public Alumno buscar(int matricula) {
		
		return dao.findById(matricula).orElse(null);
	}
	
	//validacion 
	public boolean existeAlumno(String nombre, String aPaterno, String aMaterno) {
		return dao.existsByNombreAndAPaternoAndAMaterno(nombre, aPaterno, aMaterno);
	}

}
