
package com.escuela.escuela.Service;

import java.util.List;

import com.escuela.escuela.Entity.Escuela;

interface EscuelaService {
    public void guardar(Escuela escuela);
    public void editar(Escuela escuela);
    public void eliminar(int idEscuela);
    public Escuela buscar(int idEscuela);
    public List<Escuela> listar();
}