-- Base de datos
CREATE DATABASE IF NOT EXISTS fideflix;
USE fideflix;

-- Tabla peliculas
CREATE TABLE IF NOT EXISTS peliculas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    genero VARCHAR(100) NOT NULL,
    duracion INT NOT NULL,
    clasificacion VARCHAR(50) NOT NULL,
    director VARCHAR(150) NOT NULL
);

-- Tabla series
CREATE TABLE IF NOT EXISTS series (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    genero VARCHAR(100) NOT NULL,
    duracion INT NOT NULL,
    clasificacion VARCHAR(50) NOT NULL,
    numeroTemporadas INT NOT NULL
);

-- Tabla documentales
CREATE TABLE IF NOT EXISTS documentales (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    genero VARCHAR(100) NOT NULL,
    duracion INT NOT NULL,
    clasificacion VARCHAR(50) NOT NULL,
    tema VARCHAR(150) NOT NULL
);

-- Usuario de prueba
CREATE USER IF NOT EXISTS 'fideflix_user'@'localhost'
IDENTIFIED BY 'Fideflix2026!';

-- Permisos
GRANT SELECT, INSERT, UPDATE, DELETE
ON fideflix.*
TO 'fideflix_user'@'localhost';