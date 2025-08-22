package com.escuela.escuela.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.escuela.escuela.Entity.Escuela;

@Repository
public interface RescuelaRepository extends JpaRepository<Escuela, Integer> {
    boolean existsByNombreAllIgnoreCase(String nombre);
}
