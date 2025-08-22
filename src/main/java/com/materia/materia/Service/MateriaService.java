package com.materia.materia.Service;

import java.util.List;

import com.materia.materia.Entidad.Materia;

public interface MateriaService {
    public List<Materia> listar();
    public void guardar(Materia materia);
    public void editar(Materia materia);
    public Materia buscar(int idMateria);
    public void eliminar(int idMateria);
}
