package pe.edu.tareas.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import pe.edu.tareas.dto.UsuarioDTO;

@FeignClient(name = "ms-usuarios")
public interface UsuarioClient {

    @GetMapping("/api/usuarios/{id}")
    UsuarioDTO buscarPorId(@PathVariable("id") Long id);

    @GetMapping("/api/usuarios/{id}/existe")
    Boolean existe(@PathVariable("id") Long id);
}
