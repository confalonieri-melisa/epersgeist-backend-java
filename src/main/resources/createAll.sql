CREATE TABLE IF NOT EXISTS espiritu (
id SERIAL PRIMARY KEY,
tipo VARCHAR(255) NOT NULL,
conexion int NOT NULL CHECK (between 0 and 100) default 0,
nombre VARCHAR(255) NOT NULL,
);