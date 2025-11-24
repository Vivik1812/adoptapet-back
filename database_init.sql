-- Script para crear la base de datos y tabla inicial

-- Crear base de datos (ejecutar como usuario postgres)
CREATE DATABASE adoptapet_db;

-- Conectarse a la base de datos adoptapet_db y ejecutar lo siguiente:

-- La tabla se crea automaticamente por JPA, pero este es el esquema de referencia
CREATE TABLE IF NOT EXISTS mascotas (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    especie VARCHAR(50) NOT NULL,
    raza VARCHAR(100),
    edad INTEGER NOT NULL CHECK (edad >= 0 AND edad <= 30),
    descripcion TEXT,
    imagen_url VARCHAR(500),
    es_favorito BOOLEAN NOT NULL DEFAULT false,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP
);

-- Datos de prueba (opcional)
INSERT INTO mascotas (nombre, especie, raza, edad, descripcion, imagen_url, es_favorito, created_at, updated_at)
VALUES 
    ('Max', 'Perro', 'Labrador', 3, 'Perro amigable y jugueton', 'https://images.dog.ceo/breeds/labrador/n02099712_1234.jpg', false, NOW(), NOW()),
    ('Luna', 'Gato', 'Siames', 2, 'Gata tranquila y cariñosa', 'https://cdn2.thecatapi.com/images/abc.jpg', true, NOW(), NOW()),
    ('Rocky', 'Perro', 'Pastor Aleman', 5, 'Perro protector y leal', 'https://images.dog.ceo/breeds/germanshepherd/n02106662_5678.jpg', false, NOW(), NOW());

-- Consultas utiles para verificar los datos
SELECT * FROM mascotas;
SELECT * FROM mascotas WHERE es_favorito = true;
SELECT COUNT(*) FROM mascotas;
