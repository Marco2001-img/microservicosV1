package com.mx.Alumno.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.Alumno.Entity.Alumno;
import com.mx.Alumno.Service.Implementacion;

@RestController
@RequestMapping(path = "/A")
@CrossOrigin
public class AlumnoWS {

	@Autowired
	private Implementacion service;

	@GetMapping
	public ResponseEntity<?> listar() {
		List<Alumno> al = service.listar();
		if (al.isEmpty()) {
			return ResponseEntity.ofNullable("No hay registros doisponibles");
		} else {
			return ResponseEntity.ok(al);
		}
	}

	@PostMapping
	public ResponseEntity<?> guardar(@RequestBody Alumno alumno) {
		try {
			boolean existe = service.existeAlumno(alumno.getNombre(), alumno.getaPaterno(), alumno.getaMaterno());
			if (!existe) {
				service.guardar(alumno);
				return ResponseEntity.ok("el registro se guardo");
			} else {
				return ResponseEntity.status(HttpStatus.FOUND).body("ya existe ese alumno");
			}

		} catch (IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body("ocurrio un error");

		}

	}
	
	@GetMapping("/{matricula}")
	public ResponseEntity<?> buscar(@PathVariable int matricula) {
		Alumno alumno = service.buscar(matricula);
		if (alumno != null) {
			return ResponseEntity.ok(alumno);
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encontró el alumno");
		}
	}

	
	@PutMapping
	public ResponseEntity<?> editar(@RequestBody Alumno alumno) {
		try {
			service.editar(alumno);
			return ResponseEntity.ok("El registro se actualizó");
		} catch (IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se pudo actualizar, no existe el alumno");
		}
	}

	
	@DeleteMapping("/{matricula}")
	public ResponseEntity<?> eliminar(@PathVariable int matricula) {
		try {
			service.eliminar(matricula);
			return ResponseEntity.ok("El registro se eliminó");
		} catch (IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encontró el alumno para eliminar");
		}
	}

}
