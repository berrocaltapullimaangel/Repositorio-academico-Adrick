PRAGMA foreign_keys = ON;

CREATE TABLE libros (
    id INTEGER PRIMARY KEY,
    titulo TEXT NOT NULL
);

CREATE TABLE prestamos (
    id INTEGER PRIMARY KEY,
    libro_id INTEGER NOT NULL REFERENCES libros(id),
    lector TEXT NOT NULL,
    fecha_prestamo TEXT NOT NULL,
    fecha_devolucion TEXT
);

INSERT INTO libros VALUES (1, 'Introducción a Java'), (2, 'Fundamentos de SQL');
INSERT INTO prestamos VALUES
    (1, 1, 'Lucía', '2026-11-20', NULL),
    (2, 2, 'Marco', '2026-11-21', NULL);

UPDATE prestamos
SET fecha_devolucion = '2026-11-24'
WHERE id = 2;

SELECT l.titulo, p.lector, p.fecha_prestamo
FROM prestamos AS p
JOIN libros AS l ON l.id = p.libro_id
WHERE p.fecha_devolucion IS NULL
ORDER BY p.fecha_prestamo;
