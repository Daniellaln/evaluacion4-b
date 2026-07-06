package pe.edu.tareas.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pe.edu.tareas.exception.RecursoNoEncontradoException;
import pe.edu.tareas.exception.ValidacionNegocioException;
import pe.edu.tareas.model.Tarea;
import pe.edu.tareas.repository.TareaRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class TareaService {

    private final TareaRepository tareaRepository;
    private final ValidacionService validacionService;

    public List<Tarea> listarTodas() {
        return tareaRepository.findAll();
    }

    public Tarea buscarPorId(Long id) {
        return tareaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Tarea con id " + id + " no encontrada"));
    }

    /**
     * Crea una tarea valida: antes de persistir, se comunica con ms-usuarios
     * y ms-proyectos (via Eureka + Feign) para confirmar que ambos existen.
     */
    public Tarea crear(Tarea tarea) {
        log.info("Iniciando creacion de tarea. Validando usuario {} y proyecto {}",
                tarea.getUsuarioId(), tarea.getProyectoId());

        boolean usuarioExiste = validacionService.validarUsuario(tarea.getUsuarioId());
        if (!usuarioExiste) {
            throw new ValidacionNegocioException("El usuario con id " + tarea.getUsuarioId() + " no existe");
        }

        boolean proyectoExiste = validacionService.validarProyecto(tarea.getProyectoId());
        if (!proyectoExiste) {
            throw new ValidacionNegocioException("El proyecto con id " + tarea.getProyectoId() + " no existe");
        }

        return tareaRepository.save(tarea);
    }

    public Tarea actualizar(Long id, Tarea datos) {
        Tarea existente = buscarPorId(id);
        existente.setTitulo(datos.getTitulo());
        existente.setDescripcion(datos.getDescripcion());
        if (datos.getEstado() != null) {
            existente.setEstado(datos.getEstado());
        }
        return tareaRepository.save(existente);
    }

    public Tarea cambiarEstado(Long id, String nuevoEstado) {
        Tarea existente = buscarPorId(id);
        existente.setEstado(nuevoEstado);
        return tareaRepository.save(existente);
    }

    public void eliminar(Long id) {
        Tarea existente = buscarPorId(id);
        tareaRepository.delete(existente);
    }
}
