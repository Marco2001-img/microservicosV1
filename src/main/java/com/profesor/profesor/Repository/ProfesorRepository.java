package com.profesor.profesor.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.profesor.profesor.Entity.Profesor;

@Repository
public interface ProfesorRepository extends JpaRepository<Profesor, Integer> {
    boolean existsByNombreAndAPaternoAndAMaternoAllIgnoreCase(String nombre, String aPaterno, String aMaterno);

    boolean existsByContacto(long contacto);

    List<Profesor> findByEscuela(int escuela);

    List<Profesor> findByMateria(int materia);

}
