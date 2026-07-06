package pe.edu.usuarios.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.usuarios.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
