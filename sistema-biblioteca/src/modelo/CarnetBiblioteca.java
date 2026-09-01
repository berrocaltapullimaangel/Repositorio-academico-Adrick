package modelo;

import java.time.LocalDate;

public class CarnetBiblioteca {

    private String codigo;
    private LocalDate fechaEmision;
    private boolean estado;

    public CarnetBiblioteca(String codigo, LocalDate fechaEmision) {
        this.codigo = codigo;
        this.fechaEmision = fechaEmision;
        this.estado = true;
    }

    public void activar() {
        estado = true;
    }

    public void desactivar() {
        estado = false;
    }

    public boolean isEstado() {
        return estado;
    }
}
