CREATE TABLE IF NOT EXISTS espiritu (
id SERIAL PRIMARY KEY,
nombre VARCHAR(255) NOT NULL,
tipo VARCHAR(255) NOT NULL,
conexion int NOT NULL CHECK (between 0 and 100) default 0,
);