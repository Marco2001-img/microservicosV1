package com.profesor.profesor.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.profesor.profesor.Entity.Profesor;
import com.profesor.profesor.Repository.ProfesorRepository;

@Service
public class Implementacion implements ProfesorService {
    @Autowired
    private ProfesorRepository dao;

    
    @Override
    public List<Profesor> listar() {
       return dao.findAll(Sort.by(Sort.Direction.ASC, "aPaterno"));
    }

    @Override
    public void guardar(Profesor profesor) {
        dao.save(profesor);
    }

    @Override
    public void editar(Profesor profesor) {
        dao.save(profesor);
    }

    @Override
    public void eliminar(int idProfesor) {
        dao.deleteById(idProfesor);
    }

    @Override
    public Profesor buscar(int idProfesor) {
       return dao.findById(idProfesor).orElse(null);
    }

    public boolean existeProfesor(String nombre, String aPaterno, String aMaterno) {
        return dao.existsByNombreAndAPaternoAndAMaternoAllIgnoreCase(nombre, aPaterno, aMaterno);
    }

    public boolean existeContacto(long contacto) {
        return dao.existsByContacto(contacto);
    }

    public List<Profesor> buscarPorEscuela(int escuela) {
        return dao.findByEscuela(escuela);
    }

    public List<Profesor> buscarPorMateria(int materia) {
        return dao.findByMateria(materia);
    }
    
}
