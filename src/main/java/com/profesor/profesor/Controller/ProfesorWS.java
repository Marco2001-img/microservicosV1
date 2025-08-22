package com.profesor.profesor.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties.Http;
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
import org.springframework.web.service.annotation.PatchExchange;

import com.profesor.profesor.Entity.Profesor;
import com.profesor.profesor.Service.Implementacion;

@RestController
@RequestMapping(path = "/P")
@CrossOrigin
public class ProfesorWS {
    @Autowired
    private Implementacion service;

    @GetMapping
    public ResponseEntity<?> listar() {
        List<Profesor> list = service.listar();
        if (list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } else {
            return ResponseEntity.ok(list);
        }
    }

    @PostMapping
    public ResponseEntity<?> guardar(@RequestBody Profesor profesor) {
        try {
            if (service.existeContacto(profesor.getContacto())) {
                return ResponseEntity.status(HttpStatus.CONFLICT).body("Este numero ya fue registrado");
            }

            boolean existe = service.existeProfesor(profesor.getNombre(), profesor.getaPaterno(),
                    profesor.getaMaterno());
            if (!existe) {
                service.guardar(profesor);
                return ResponseEntity.ok("EL REGISTRO SE GURADO CORRECTAMENTE");
            } else {
                return ResponseEntity.status(HttpStatus.FOUND).body("El profesor ya existe");
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Error al guardar el registro: " + e.getMessage());

        }
    }

    @GetMapping("/{idProfesor}")
    public ResponseEntity<?> buscar(@PathVariable int idProfesor) {
        Profesor encontrado = service.buscar(idProfesor);
        if (encontrado == null) {
            return ResponseEntity.ofNullable("El registro no se encontró");
        } else {
            return ResponseEntity.ok(encontrado);
        }
    }

    @PutMapping
    public ResponseEntity<?> editar(@RequestBody Profesor profesor){
        Profesor encontrado = service.buscar(profesor.getIdProfesor());
        if(encontrado == null){
            return ResponseEntity.ofNullable("el registro no existe");
    }else{
        service.editar(profesor);
        return ResponseEntity.ok("el registro se edito");
        }
    }

    @DeleteMapping("/{idProfesor}")
    public ResponseEntity<?> eliminar(@PathVariable int idProfesor) {
        Profesor encProfesor = service.buscar(idProfesor);
        if (encProfesor == null) {
            return ResponseEntity.ofNullable("El registro no existe");
        } else {
            service.eliminar(idProfesor);
            return ResponseEntity.ok("el registro fue eliminado");
        }

    }

    @GetMapping("buscarPorMateria/{materia}")
    public ResponseEntity<?> buscarPorMateria(@PathVariable int materia){
        List<Profesor> materias = service.buscarPorMateria(materia);
        return ResponseEntity.ok(materias);    
    }

    @GetMapping("buscarPorEscuela/{escuela}")
    public ResponseEntity<?> buscarPorEscuela(@PathVariable int escuela){
        List<Profesor> escuelas = service.buscarPorEscuela(escuela);
        return ResponseEntity.ok(escuelas);
    }
}