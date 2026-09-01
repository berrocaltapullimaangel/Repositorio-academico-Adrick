package servicio;

import java.time.LocalDate;
import modelo.DetallePrestamo;
import modelo.Material;
import modelo.Prestamo;
import modelo.Usuario;

public class ServicioPrestamo {

    public Prestamo registrarPrestamo(Usuario usuario, Material material) {

        if (usuario == null || material == null) {
            System.out.println("Datos del prestamo incorrectos.");
            return null;
        }

        if (!material.isDisponible()) {
            System.out.println("El material no esta disponible.");
            return null;
        }

        LocalDate fechaActual = LocalDate.now();

        LocalDate fechaDevolucion = fechaActual.plusDays(
                material.getDiasPrestamo()
        );

        Prestamo prestamo = new Prestamo(
                "P" + System.currentTimeMillis(),
                fechaActual,
                fechaDevolucion
        );

        DetallePrestamo detalle = new DetallePrestamo(
                material,
                fechaDevolucion
        );

        prestamo.agregarDetalle(detalle);

        usuario.agregarPrestamo(prestamo);

        System.out.println("Prestamo registrado correctamente.");
        System.out.println("Fecha de devolucion: " + fechaDevolucion);

        return prestamo;
    }

    public void registrarDevolucion(Prestamo prestamo) {

        if (prestamo == null) {
            System.out.println("Prestamo no encontrado.");
            return;
        }

        if (prestamo.isDevuelto()) {
            System.out.println("Este prestamo ya fue devuelto.");
            return;
        }

        prestamo.devolver();

        System.out.println("Devolucion registrada correctamente.");
    }
}
