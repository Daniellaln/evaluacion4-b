package pe.edu.tareas.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import pe.edu.tareas.client.ProyectoClient;
import pe.edu.tareas.client.UsuarioClient;
import pe.edu.tareas.exception.ValidacionNegocioException;

/**
 * Servicio encargado de validar, mediante comunicacion entre microservicios
 * (Feign + Eureka), que el usuario y el proyecto asociados a una tarea
 * realmente existan antes de crear la tarea. Aplica Circuit Breaker y Retry
 * (Resilience4j) para tolerar fallos temporales de ms-usuarios / ms-proyectos.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ValidacionService {

    private final UsuarioClient usuarioClient;
    private final ProyectoClient proyectoClient;

    @Value("${mensajes.servicio-no-disponible:No fue posible consultar el servicio. Intente nuevamente.}")
    private String mensajeServicioNoDisponible;

    @CircuitBreaker(name = "usuariosService", fallbackMethod = "fallbackUsuario")
    @Retry(name = "usuariosService")
    public boolean validarUsuario(Long usuarioId) {
        log.info("Validando existencia de usuario id={} en ms-usuarios", usuarioId);
        Boolean existe = usuarioClient.existe(usuarioId);
        return Boolean.TRUE.equals(existe);
    }

    @CircuitBreaker(name = "proyectosService", fallbackMethod = "fallbackProyecto")
    @Retry(name = "proyectosService")
    public boolean validarProyecto(Long proyectoId) {
        log.info("Validando existencia de proyecto id={} en ms-proyectos", proyectoId);
        Boolean existe = proyectoClient.existe(proyectoId);
        return Boolean.TRUE.equals(existe);
    }

    // Fallback: se ejecuta cuando ms-usuarios no responde (circuito abierto o reintentos agotados)
    public boolean fallbackUsuario(Long usuarioId, Throwable t) {
        log.error("Fallback activado para usuario id={}. Motivo: {}", usuarioId, t.toString());
        throw new ValidacionNegocioException(mensajeServicioNoDisponible + " (servicio: usuarios)");
    }

    // Fallback: se ejecuta cuando ms-proyectos no responde (circuito abierto o reintentos agotados)
    public boolean fallbackProyecto(Long proyectoId, Throwable t) {
        log.error("Fallback activado para proyecto id={}. Motivo: {}", proyectoId, t.toString());
        throw new ValidacionNegocioException(mensajeServicioNoDisponible + " (servicio: proyectos)");
    }
}
