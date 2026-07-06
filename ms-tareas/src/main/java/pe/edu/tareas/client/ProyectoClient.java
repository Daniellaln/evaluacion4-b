package pe.edu.tareas.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import pe.edu.tareas.dto.ProyectoDTO;

@FeignClient(name = "ms-proyectos")
public interface ProyectoClient {

    @GetMapping("/api/proyectos/{id}")
    ProyectoDTO buscarPorId(@PathVariable("id") Long id);

    @GetMapping("/api/proyectos/{id}/existe")
    Boolean existe(@PathVariable("id") Long id);
}
