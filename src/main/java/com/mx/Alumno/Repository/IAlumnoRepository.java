package com.mx.Alumno.Repository;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mx.Alumno.Entity.Alumno;

@Repository
public interface IAlumnoRepository extends JpaRepository<Alumno, Integer>{
	
	public List<Alumno> findByEscuela(int escuela);
	boolean existsByNombreAndAPaternoAndAMaterno(String nombre, String aPaterno, String aMaterno);
	

}
