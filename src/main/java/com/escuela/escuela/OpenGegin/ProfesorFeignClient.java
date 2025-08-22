package com.escuela.escuela.OpenGegin;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.escuela.escuela.DTO.Profesor;

@FeignClient(name = "profesor", url = "http://localhost:8012", path = "/P")
public interface ProfesorFeignClient {
    
    @GetMapping("buscarPorEscuela/{escuela}")
    public List<Profesor> buscarPorEscuela(@PathVariable int escuela);
}
