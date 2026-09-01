package modelo;

import java.time.LocalDate;

public class DetallePrestamo {

    private Material material;
    private LocalDate fechaDevolucion;
    private boolean devuelto;

    public DetallePrestamo(Material material, LocalDate fechaDevolucion) {
        this.material = material;
        this.fechaDevolucion = fechaDevolucion;
        this.devuelto = false;

    }

    public void marcarDevuelto() {
        devuelto = true;
        material.setDisponible(true);
    }

    public Material getMaterial() {
        return material;
    }

    public boolean isDevuelto() {
        return devuelto;
    }
}
