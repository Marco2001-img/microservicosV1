package com.materia.materia.Controller;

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

import com.materia.materia.DTO.Profesor;
import com.materia.materia.Entidad.Materia;
import com.materia.materia.Service.ImplementacionMateria;

@RestController
@RequestMapping(path = "/M")
@CrossOrigin
public class MateriaWS {
    @Autowired
    private ImplementacionMateria service;

    @GetMapping
    public ResponseEntity<?> listar() {
        List<Materia> lista = service.listar();
        if (lista.isEmpty()) {
            return ResponseEntity.ofNullable("no hay registros en la base de datos");
        } else {
            return ResponseEntity.ok(lista);
        }
    }

    @PostMapping("/guardar")
    public ResponseEntity<?> guardar(@RequestBody Materia materia) {
        try {
            boolean mate = service.existsMateria(materia.getNombre(), materia.getGrado());
            if (!mate) {
                service.guardar(materia);
                return ResponseEntity.ok("la materia fue registrada");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("la materia ya fue registrada");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("ocurrio un error");
        }
    }

    @GetMapping("/{idMateria}")
    public ResponseEntity<?> buscar(@PathVariable int idMateria) {
        try {
            Materia materia = service.buscar(idMateria);
            if (materia != null) {
                return ResponseEntity.ok(materia);
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Materia no encontrada");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Ocurrió un error al buscar la materia");
        }
    }

    @PutMapping
    public ResponseEntity<?> editar(@RequestBody Materia materia) {
        try {
            Materia existente = service.buscar(materia.getIdMateria());
            if (existente != null) {
                service.editar(materia);
                return ResponseEntity.ok("Materia actualizada correctamente");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Materia no encontrada");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Ocurrió un error al editar la materia");
        }
    }

    @DeleteMapping("/{idMateria}")
    public ResponseEntity<?> eliminar(@PathVariable int idMateria) {
        try {
            Materia existente = service.buscar(idMateria);
            if (existente != null) {
                service.eliminar(idMateria);
                return ResponseEntity.ok("Materia eliminada correctamente");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Materia no encontrada");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Ocurrió un error al eliminar la materia");
        }
    }

    @GetMapping(path = "buscarEscuela/{escuela}")
    public ResponseEntity<?> BuscarPorEscuela(@PathVariable("escuela") int escuela) {
        List<Materia> mates = service.buscarMateria(escuela);
        return ResponseEntity.ok(mates);
    }

    @GetMapping("/profesores/{materia}")
    public ResponseEntity<?> listarProfesores(@PathVariable int materia) {
        try {
            Materia mates = service.buscar(materia);
            if (mates == null) {
                return ResponseEntity.ofNullable("Materia no encontrada");
            }
            List<Profesor> profes = service.obtenerProfe(materia);
            if (profes.isEmpty()) {
                return ResponseEntity.ok("No hay profesores registrados para esta materia");
            } else {
                return ResponseEntity.ok(profes);
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("el servicio no esta disonibles");
        }
    }

}
