-- Ya ejecutada previamente en pgAdmin. Se documenta aquí para que el
-- repositorio tenga el esquema completo de la base de datos.

CREATE TABLE movimientos_inventario (
    id SERIAL PRIMARY KEY,
    producto_id INT REFERENCES productos(id),
    tipo VARCHAR(10) NOT NULL, -- 'entrada' o 'salida'
    cantidad INT NOT NULL,
    motivo VARCHAR(100),
    fecha TIMESTAMP DEFAULT NOW()
);
