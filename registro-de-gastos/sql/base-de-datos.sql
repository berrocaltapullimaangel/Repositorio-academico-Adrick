PRAGMA foreign_keys = ON;

CREATE TABLE categorias (
    id INTEGER PRIMARY KEY,
    nombre TEXT NOT NULL UNIQUE
);

CREATE TABLE gastos (
    id INTEGER PRIMARY KEY,
    descripcion TEXT NOT NULL CHECK (length(trim(descripcion)) BETWEEN 1 AND 80),
    monto_centimos INTEGER NOT NULL CHECK (typeof(monto_centimos) = 'integer' AND monto_centimos > 0),
    fecha TEXT NOT NULL CHECK (date(fecha, '+0 days') IS NOT NULL AND date(fecha, '+0 days') = fecha),
    categoria_id INTEGER NOT NULL REFERENCES categorias(id)
);

INSERT INTO categorias (id, nombre) VALUES
    (1, 'Comida'),
    (2, 'Transporte'),
    (3, 'Estudios'),
    (4, 'Otros');

INSERT INTO gastos (descripcion, monto_centimos, fecha, categoria_id) VALUES
    ('Almuerzo', 1500, '2026-11-10', 1),
    ('Pasaje', 350, '2026-11-10', 2),
    ('Cuaderno', 1250, '2026-11-12', 3),
    ('Merienda', 800, '2026-12-01', 1);
