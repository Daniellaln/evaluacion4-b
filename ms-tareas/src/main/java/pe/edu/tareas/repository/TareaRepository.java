package pe.edu.tareas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.tareas.model.Tarea;

public interface TareaRepository extends JpaRepository<Tarea, Long> {
}
