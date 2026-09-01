package modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Prestamo {

    private String codigo;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    private boolean devuelto;
    private List<DetallePrestamo> detalles;

    public Prestamo(String codigo, LocalDate fechaPrestamo,
                    LocalDate fechaDevolucion) {

        this.codigo = codigo;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
        this.devuelto = false;
        this.detalles = new ArrayList<>();
    }


    public void agregarDetalle(DetallePrestamo detalle) {

        if (!detalle.getMaterial().isDisponible()) {
            System.out.println("El material no está disponible.");
            return;
        }

        detalles.add(detalle);
        detalle.getMaterial().setDisponible(false);
    }


    public void devolver() {
        devuelto = true;

        for (DetallePrestamo detalle : detalles) {
            if (!detalle.isDevuelto()) {
                detalle.marcarDevuelto();
            }
        }
    }

    public boolean isDevuelto() {
        return devuelto;
    }

    @Override
    public String toString() {
        return "Préstamo: " + codigo
                + " | Fecha: " + fechaPrestamo
                + " | Devuelto: " + devuelto;
    }
}
