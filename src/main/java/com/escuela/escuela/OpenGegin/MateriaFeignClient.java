package com.escuela.escuela.OpenGegin;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.escuela.escuela.DTO.Materia;

@FeignClient(name = "materia", url = "http://localhost:8080", path = "/M")
public interface MateriaFeignClient {
    
    @GetMapping(path = "buscarEscuela/{escuela}")
    public List<Materia> BuscarPorEscuela(@PathVariable("escuela") int escuela);
}
