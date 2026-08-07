-- Ejecutar en pgAdmin/psql sobre la base de datos "donlalo".
-- Necesaria para que el módulo de Clientes funcione (Guardar/Buscar/Eliminar).

CREATE TABLE clientes (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    telefono VARCHAR(20),
    correo VARCHAR(100)
);
