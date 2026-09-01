package modelo;

import java.util.HashSet;
import java.util.Set;

public class Autor {

    private int id;
    private String nombre;
    private String nacionalidad;
    private Set<Libro> libros;

    public Autor(int id, String nombre, String nacionalidad) {
        this.id = id;
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
        this.libros = new HashSet<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    public Set<Libro> getLibros() {
        return libros;
    }

    public int getId() {
        return id;
    }
}
