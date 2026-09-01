# Registro de gastos personales

Aplicación sencilla hecha con HTML, CSS y JavaScript. Permite registrar gastos en soles, editarlos, eliminarlos y consultar los totales por mes y categoría. Incluye tres gastos de ejemplo.

![Vista del registro de gastos](captura.png)

## Cómo ejecutarlo

Desde la carpeta del proyecto, inicia un servidor local con Python 3.

```sh
python3 -m http.server 3001 --bind 127.0.0.1
```

Abre `http://127.0.0.1:3001` en el navegador. Los gastos se guardan en el navegador con `localStorage`. Usa la misma dirección y el mismo navegador para recuperar tus datos.

## Demo para la entrevista

1. Agrega un almuerzo de S/ 15 en la categoría Comida.
2. Edita el gasto y cambia el monto a S/ 18. El total del mes y el subtotal de Comida aumentarán S/ 3.
3. Cambia el mes y vuelve al mes del gasto.
4. Recarga la página y comprueba que el gasto conserva el monto editado. Luego elimínalo.

## Qué se practica

- Formularios, validaciones y eventos del navegador.
- Arreglos y operaciones con `filter`, `map` y `reduce`.
- Fechas y almacenamiento local. Los montos se suman como céntimos enteros y se presentan en soles.

## Base de datos básica en SQL

El ejemplo usa SQLite y se ejecuta por separado. La aplicación web guarda sus datos con `localStorage`.

- [base-de-datos.sql](sql/base-de-datos.sql) crea las tablas `categorias` y `gastos` y carga cuatro gastos ficticios.
- [consultas.sql](sql/consultas.sql) muestra cómo listar gastos con `JOIN`, filtrar por mes con `WHERE` y calcular subtotales con `SUM` y `GROUP BY`.

Cada gasto pertenece a una categoría mediante la clave foránea `categoria_id`. Los importes se guardan en céntimos enteros para que la suma sea exacta.

Con la herramienta de línea de comandos `sqlite3` instalada, ejecuta desde la carpeta `registro-de-gastos` con un archivo de base de datos nuevo:

```sh
sqlite3 gastos.db < sql/base-de-datos.sql
sqlite3 -header -column gastos.db < sql/consultas.sql
```

El total de noviembre debe ser **S/ 31,00**. La merienda de diciembre sirve para comprobar el filtro por mes.
