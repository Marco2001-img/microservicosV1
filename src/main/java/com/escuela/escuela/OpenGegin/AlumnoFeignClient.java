package com.escuela.escuela.OpenGegin;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.escuela.escuela.DTO.Alumno;

@FeignClient(name = "Alumno", url = "http://localhost:8010", path = "/A")
public interface AlumnoFeignClient {
    
    @GetMapping(path = "buscarPorEscuela/{escuela}")
	public List<Alumno> buscarPorEscuela(@PathVariable int escuela);
}
