
package modelo;

import java.time.LocalDate;

public class Revista extends Material {

    private int numeroEdicion;
    private LocalDate fechaPublicacion;

    public Revista(String codigo, String titulo, int anio,
                   int numeroEdicion, LocalDate fechaPublicacion) {

        super(codigo, titulo, anio);
        this.numeroEdicion = numeroEdicion;
        this.fechaPublicacion = fechaPublicacion;
    }

    @Override
    public int getDiasPrestamo() {
        return 7;
    }


    @Override
    public void mostrarDetalle() {

        System.out.println("\n--- INFORMACION DE LA REVISTA ---");
        System.out.println("Codigo: " + codigo);
        System.out.println("Titulo: " + titulo);
        System.out.println("Anio: " + anio);
        System.out.println("Numero de edicion: " + numeroEdicion);
        System.out.println("Fecha de publicacion: " + fechaPublicacion);
        System.out.println("Disponible: " + disponible);
    }

}
