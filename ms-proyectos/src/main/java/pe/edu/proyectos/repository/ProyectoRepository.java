package pe.edu.proyectos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.proyectos.model.Proyecto;

public interface ProyectoRepository extends JpaRepository<Proyecto, Long> {
}
