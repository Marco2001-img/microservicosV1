package com.escuela.escuela.Controller;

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

import com.escuela.escuela.DTO.Alumno;
import com.escuela.escuela.DTO.Profesor;
import com.escuela.escuela.Entity.Escuela;
import com.escuela.escuela.Service.ImplementacionEscuela;

@RestController
@RequestMapping(path = "/E")
@CrossOrigin
public class EscuelaWS {
    @Autowired
    private ImplementacionEscuela service;

    @GetMapping
    public ResponseEntity<?> listar() {
        List<Escuela> esc = service.listar();
        if (esc.isEmpty()) {
            return ResponseEntity.ofNullable("NO hsy registros disónibles");
        } else {
            return ResponseEntity.ok(esc);

        }
    }

    @PostMapping
    public ResponseEntity<?> guardar(@RequestBody Escuela escuela) {
        try {
            boolean existe = service.existeEscuela(escuela.getNombre());
            if (!existe) {
                service.guardar(escuela);
                return ResponseEntity.ok("Escuela guardada correctamente");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El registro ya existe");
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.internalServerError().body("ocurrio un error");
        }
    }

    @PutMapping
    public ResponseEntity<?> editar(@RequestBody Escuela escuela) {
        Escuela existe = service.buscar(escuela.getIdEscuela());
        if (existe == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("el registro no existe");
        } else {
            service.editar(escuela);
            return ResponseEntity.ok("Escuela editada correctamente");
        }
    }

    @GetMapping(path = "/{idEscuela}")
    public ResponseEntity<?> buscar(@PathVariable int idEscuela) {
        Escuela existe = service.buscar(idEscuela);
        if (existe == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El registro no existe");
        } else {
            return ResponseEntity.ok(existe);
        }
    }

    @DeleteMapping(path = "/{idEscuela}")
    public ResponseEntity<?> eliminar(@PathVariable int idEscuela) {
        Escuela existe = service.buscar(idEscuela);
        if (existe == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El registro no existe");
        } else {
            service.eliminar(idEscuela);
            return ResponseEntity.ok("Escuela eliminada correctamente");
        }
    }

    @GetMapping("/alumno/{escuela}")
    public ResponseEntity<?> alumnos(@PathVariable int escuela) {
        try {
            Escuela esc = service.buscar(escuela);
            if (esc == null) {
                return ResponseEntity.ofNullable("no hay concidencias");
            } else {
                List<Alumno> alus = service.listarAlumnos(escuela);
                if (alus.isEmpty()) {
                    return ResponseEntity.ofNullable("no hay registrados");
                } else {
                    return ResponseEntity.ok(alus);
                }
            }

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("ocurrio un error");
        }

    }

    @GetMapping("/materias/{escuela}")
    public ResponseEntity<?> materias(@PathVariable int escuela) {
        try {
            Escuela esc = service.buscar(escuela);
            if (esc == null) {
                return ResponseEntity.ofNullable("No hay coincidencias");
            } else {
                List<?> mats = service.listarMaterias(escuela);
                if (mats.isEmpty()) {
                    return ResponseEntity.ofNullable("No hay materias registradas");
                } else {
                    return ResponseEntity.ok(mats);
                }
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Ocurrió un error");
        }
    }

    @GetMapping("/profesores/{escuela}")
    public ResponseEntity<?> profesores(@PathVariable int escuela) {
        try {
            Escuela esc = service.buscar(escuela);
            if (esc == null) {
                return ResponseEntity.ofNullable("No hay coincidencias");
            } else {
                List<Profesor> profs = service.listarProfesores(escuela);
                if (profs.isEmpty()) {
                    return ResponseEntity.ofNullable("No hay profesores registrados");
                } else {
                    return ResponseEntity.ok(profs);
                }
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Ocurrió un error");
        }
    }

}
