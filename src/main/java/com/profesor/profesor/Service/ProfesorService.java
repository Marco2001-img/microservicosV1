package com.profesor.profesor.Service;

import java.util.List;

import com.profesor.profesor.Entity.Profesor;

public interface ProfesorService {
    public List<Profesor> listar();
    public void guardar(Profesor profesor);
    public void editar(Profesor profesor);
    public void eliminar(int idProfesor);
    public Profesor buscar(int idProfesor);
}
