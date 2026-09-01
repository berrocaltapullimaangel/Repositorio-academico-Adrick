package modelo;

import java.util.ArrayList;
import java.util.List;

public class Libro extends Material {

    private String isbn;
    private String categoria;
    private List<Autor> autores;

    public Libro(String codigo, String titulo, int anio,
                 String isbn, String categoria) {

        super(codigo, titulo, anio);
        this.isbn = isbn;
        this.categoria = categoria;
        this.autores = new ArrayList<>();
    }

    public void agregarAutor(Autor autor) {
        if (autores.add(autor)) {
            autor.agregarLibro(this);
        }
    }

    @Override
    public int getDiasPrestamo() {
        return 15;
    }


    @Override
    public void mostrarDetalle() {

        System.out.println("\n--- INFORMACION DEL LIBRO ---");
        System.out.println("Codigo: " + codigo);
        System.out.println("Titulo: " + titulo);
        System.out.println("Anio: " + anio);
        System.out.println("ISBN: " + isbn);
        System.out.println("Categoria: " + categoria);

        System.out.println("Autores:");

        if (autores.isEmpty()) {
            System.out.println("Sin autores registrados.");
        } else {
            for (Autor autor : autores) {
                System.out.println("- " + autor.getNombre());
            }
        }

        System.out.println("Disponible: " + disponible);
    }

}
