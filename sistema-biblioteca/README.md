# Sistema de biblioteca en Java

Aplicación de consola para registrar libros, revistas, usuarios y autores. Permite buscar materiales, gestionar carnés y registrar préstamos y devoluciones. Los datos se mantienen en memoria durante la ejecución.

## Cómo ejecutarlo

Con un JDK instalado, ejecuta desde la carpeta `sistema-biblioteca` en Bash:

```sh
mkdir -p out
find src -name '*.java' -print0 | xargs -0 javac -encoding UTF-8 -d out
java -cp out App
```

Para una demo rápida, elige **2** para registrar un libro, **4** para ver el catálogo, **5** para buscarlo por título y **0** para salir.
