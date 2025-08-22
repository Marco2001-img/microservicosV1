package com.escuela.escuela.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.escuela.escuela.DTO.Alumno;
import com.escuela.escuela.DTO.Materia;
import com.escuela.escuela.DTO.Profesor;
import com.escuela.escuela.Entity.Escuela;
import com.escuela.escuela.OpenGegin.AlumnoFeignClient;
import com.escuela.escuela.OpenGegin.MateriaFeignClient;
import com.escuela.escuela.OpenGegin.ProfesorFeignClient;
import com.escuela.escuela.Repository.RescuelaRepository;

@Service
public class ImplementacionEscuela implements EscuelaService{

    @Autowired
    private RescuelaRepository  dao;

    @Override
    public void guardar(Escuela escuela) {
      dao.save(escuela);
    }

    @Override
    public void editar(Escuela escuela) {
       dao.save(escuela);
    }

    @Override
    public void eliminar(int idEscuela) {
       dao.deleteById(idEscuela);
    }

    @Override
    public Escuela buscar(int idEscuela) {
        return dao.findById(idEscuela).orElse(null);
    }

    @Override
    public List<Escuela> listar() {
       return dao.findAll(Sort.by(Sort.Direction.ASC, "idEscuela"));
    }

    public boolean existeEscuela(String nombre) {
        return dao.existsByNombreAllIgnoreCase(nombre);
    }

    //conectando microservicos

    @Autowired
    private AlumnoFeignClient aluFC;

    public List<Alumno> listarAlumnos(int escuela){
        List<Alumno> alumnos = aluFC.buscarPorEscuela(escuela);
        return alumnos;
    }

    //Materia
    @Autowired
    private MateriaFeignClient matFC;

    public List<Materia> listarMaterias(int escuela){
        List<Materia> materias = matFC.BuscarPorEscuela(escuela);
        return materias;
    }

    //Profesor
    @Autowired
    private ProfesorFeignClient profeFC;
    public List<Profesor> listarProfesores(int escuela){
        List<Profesor> profesores = profeFC.buscarPorEscuela(escuela);
        return profesores;
    }
}
