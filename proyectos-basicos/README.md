# Cinco mini proyectos en Java y SQL

Ejecuta los comandos desde la carpeta `proyectos-basicos`.

## Java

Usa Java 11 o superior para ejecutar cada archivo fuente desde la terminal.

| Proyecto | Comando | Ejemplo |
| --- | --- | --- |
| Conversor de distancias | `java java/Conversor.java` | Elige la opción 1 e ingresa 10 km. Obtendrás aproximadamente 6,21 millas. |
| Promedio de notas | `java java/PromedioNotas.java` | Ingresa 12, 14 y 16. El promedio es 14,00 y el resultado es Aprobado. |
| Lista de tareas | `java java/ListaTareas.java` | Agrega una tarea, lista las pendientes y marca la tarea 1 como completada. La lista se guarda en memoria durante la ejecución. |

Para ingresar decimales, usa un punto.

## SQL

Los scripts incluyen tablas, datos ficticios y consultas. Con la herramienta de consola de SQLite instalada, puedes ejecutarlos sobre una base en memoria.

| Proyecto | Comando | Resultado esperado |
| --- | --- | --- |
| Préstamos de biblioteca | `sqlite3 -header -column :memory: < sql/biblioteca.sql` | La devolución se registra con `UPDATE` y el listado de pendientes muestra el préstamo de Lucía. |
| Matrículas por curso | `sqlite3 -header -column :memory: < sql/matriculas.sql` | Programación tiene 2 inscritos, Base de datos tiene 1 y Redes tiene 0. |

Puedes explicar cómo `JOIN` relaciona los préstamos con sus libros y cómo `LEFT JOIN` conserva los cursos sin inscritos.
