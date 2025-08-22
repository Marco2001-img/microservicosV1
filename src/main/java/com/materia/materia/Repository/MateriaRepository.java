package com.materia.materia.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.materia.materia.Entidad.Materia;

@Repository
public interface MateriaRepository extends JpaRepository<Materia,Integer>{
    public List<Materia> findByEscuela(int escuela);
    boolean existsByNombreAndGrado(String nombre, String grado);
    
}
