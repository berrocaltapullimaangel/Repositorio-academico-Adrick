PRAGMA foreign_keys = ON;

CREATE TABLE estudiantes (
    id INTEGER PRIMARY KEY,
    nombre TEXT NOT NULL
);

CREATE TABLE cursos (
    id INTEGER PRIMARY KEY,
    nombre TEXT NOT NULL
);

CREATE TABLE matriculas (
    estudiante_id INTEGER NOT NULL REFERENCES estudiantes(id),
    curso_id INTEGER NOT NULL REFERENCES cursos(id),
    PRIMARY KEY (estudiante_id, curso_id)
);

INSERT INTO estudiantes VALUES (1, 'Ana'), (2, 'Luis');
INSERT INTO cursos VALUES (1, 'Programación'), (2, 'Base de datos'), (3, 'Redes');
INSERT INTO matriculas VALUES (1, 1), (1, 2), (2, 1);

SELECT c.nombre AS curso, COUNT(m.estudiante_id) AS inscritos
FROM cursos AS c
LEFT JOIN matriculas AS m ON m.curso_id = c.id
GROUP BY c.id, c.nombre
ORDER BY c.id;
