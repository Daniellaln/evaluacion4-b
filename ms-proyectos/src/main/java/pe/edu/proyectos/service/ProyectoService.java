package pe.edu.proyectos.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.edu.proyectos.exception.RecursoNoEncontradoException;
import pe.edu.proyectos.model.Proyecto;
import pe.edu.proyectos.repository.ProyectoRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProyectoService {

    private final ProyectoRepository proyectoRepository;

    public List<Proyecto> listarTodos() {
        return proyectoRepository.findAll();
    }

    public Proyecto buscarPorId(Long id) {
        return proyectoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Proyecto con id " + id + " no encontrado"));
    }

    public Proyecto crear(Proyecto proyecto) {
        if (proyecto.getEstado() == null || proyecto.getEstado().isBlank()) {
            proyecto.setEstado("PLANIFICADO");
        }
        return proyectoRepository.save(proyecto);
    }

    public Proyecto actualizar(Long id, Proyecto datos) {
        Proyecto existente = buscarPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setDescripcion(datos.getDescripcion());
        existente.setFechaInicio(datos.getFechaInicio());
        existente.setEstado(datos.getEstado());
        return proyectoRepository.save(existente);
    }

    public void eliminar(Long id) {
        Proyecto existente = buscarPorId(id);
        proyectoRepository.delete(existente);
    }

    public boolean existe(Long id) {
        return proyectoRepository.existsById(id);
    }
}
