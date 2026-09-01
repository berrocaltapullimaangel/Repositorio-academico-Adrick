-- Listar los gastos con los nombres de sus categorías.
SELECT g.descripcion, c.nombre AS categoria, g.fecha,
       g.monto_centimos / 100.0 AS monto_soles
FROM gastos AS g
JOIN categorias AS c ON c.id = g.categoria_id
ORDER BY g.fecha DESC, g.id DESC;

-- Total de noviembre de 2026 en soles.
SELECT COALESCE(SUM(monto_centimos), 0) / 100.0 AS total_soles
FROM gastos
WHERE fecha >= '2026-11-01' AND fecha < '2026-12-01';

-- Subtotales de noviembre por categoría, incluyendo las que no tienen gastos.
SELECT c.nombre AS categoria,
       COALESCE(SUM(g.monto_centimos), 0) / 100.0 AS subtotal_soles
FROM categorias AS c
LEFT JOIN gastos AS g ON g.categoria_id = c.id
    AND g.fecha >= '2026-11-01' AND g.fecha < '2026-12-01'
GROUP BY c.id, c.nombre
ORDER BY c.id;
