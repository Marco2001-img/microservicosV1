package com.materia.materia.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.materia.materia.DTO.Profesor;
import com.materia.materia.Entidad.Materia;
import com.materia.materia.Repository.MateriaRepository;
import com.netflix.discovery.converters.Auto;
import org.springframework.web.client.RestTemplate;

@Service
public class ImplementacionMateria implements MateriaService{

    @Autowired
    private MateriaRepository dao;

    @Override
    public List<Materia> listar() {
       return dao.findAll(Sort.by(Sort.Direction.ASC, "nombre"));
    }

    @Override
    public void guardar(Materia materia) {
        dao.save(materia);
    }

    @Override
    public void editar(Materia materia) {
        dao.save(materia);
    }

    @Override
    public Materia buscar(int idMateria) {
      return dao.findById(idMateria).orElse(null);
    }

    @Override
    public void eliminar(int idMateria) {
       dao.deleteById(idMateria);
    }


    public boolean existsMateria(String Materia, String grado){
        return dao.existsByNombreAndGrado(Materia, grado);
    }

    public List<Materia> buscarMateria(int escuela){
        return dao.findByEscuela(escuela);

    }

    //comunicacon entre microservicios
    @Autowired
    private RestTemplate rtTemplate;

    public List<Profesor> obtenerProfe(int materia){
        List<Profesor> profes = rtTemplate.getForObject("http://localhost:8012/P/buscarPorMateria/" + materia, List.class);
        return profes;
    }
    
}
