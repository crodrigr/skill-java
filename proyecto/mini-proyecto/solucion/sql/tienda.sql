-- Base de datos del mini proyecto. Se puede ejecutar mas de una vez.
SET NAMES utf8mb4;

CREATE DATABASE IF NOT EXISTS tienda CHARACTER SET utf8mb4;

USE tienda;

CREATE TABLE IF NOT EXISTS productos (
    codigo VARCHAR(20) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    precio DECIMAL(10, 2) NOT NULL,
    stock INT NOT NULL
);

INSERT IGNORE INTO productos (codigo, nombre, precio, stock) VALUES
    ('P001', 'Cuaderno', 3.50, 20),
    ('P002', 'Lápiz', 0.80, 100),
    ('P003', 'Calculadora', 15.00, 5);
