-- =========================================================
-- Script de inicializacion de base de datos
-- Sistema de Gestion de Proyectos - Arquitectura Microservicios
-- Cada microservicio tiene su propia base de datos (sin tablas compartidas)
-- =========================================================

CREATE DATABASE IF NOT EXISTS db_usuarios CHARACTER SET utf8mb4;
CREATE DATABASE IF NOT EXISTS db_proyectos CHARACTER SET utf8mb4;
CREATE DATABASE IF NOT EXISTS db_tareas CHARACTER SET utf8mb4;

-- =========================================================
-- BASE DE DATOS: db_usuarios (microservicio ms-usuarios)
-- =========================================================
USE db_usuarios;

CREATE TABLE IF NOT EXISTS usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    rol VARCHAR(40) NOT NULL,
    fecha_registro DATETIME
);

INSERT INTO usuarios (nombre, email, rol, fecha_registro) VALUES
('Ricardo Coello', 'ricardo.coello@empresa.com', 'ADMIN', NOW()),
('Ana Torres', 'ana.torres@empresa.com', 'DESARROLLADOR', NOW()),
('Luis Ramirez', 'luis.ramirez@empresa.com', 'DESARROLLADOR', NOW());

-- =========================================================
-- BASE DE DATOS: db_proyectos (microservicio ms-proyectos)
-- =========================================================
USE db_proyectos;

CREATE TABLE IF NOT EXISTS proyectos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(150) NOT NULL,
    descripcion VARCHAR(500),
    fecha_inicio DATE,
    estado VARCHAR(30) NOT NULL
);

INSERT INTO proyectos (nombre, descripcion, fecha_inicio, estado) VALUES
('Modernizacion de Procesos', 'Migracion a arquitectura de microservicios', CURDATE(), 'EN_CURSO'),
('Portal Interno', 'Portal de gestion interna de la empresa', CURDATE(), 'PLANIFICADO');

-- =========================================================
-- BASE DE DATOS: db_tareas (microservicio ms-tareas)
-- =========================================================
USE db_tareas;

CREATE TABLE IF NOT EXISTS tareas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    descripcion VARCHAR(500),
    estado VARCHAR(30) NOT NULL,
    proyecto_id BIGINT NOT NULL,
    usuario_id BIGINT NOT NULL,
    fecha_creacion DATETIME
);

INSERT INTO tareas (titulo, descripcion, estado, proyecto_id, usuario_id, fecha_creacion) VALUES
('Configurar Eureka Server', 'Levantar servidor de descubrimiento', 'COMPLETADA', 1, 1, NOW()),
('Diseñar API Gateway', 'Configurar rutas del gateway', 'EN_PROGRESO', 1, 2, NOW());
