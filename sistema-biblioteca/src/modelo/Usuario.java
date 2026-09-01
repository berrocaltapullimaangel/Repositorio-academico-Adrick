package modelo;

import java.util.ArrayList;
import java.util.List;

public class Usuario extends Persona {

    private String codigo;
    private CarnetBiblioteca carnet;
    private List<Prestamo> prestamos;

    public Usuario(int id, String nombre, String apellido,
                   String dni, String correo, String codigo) {

        super(id, nombre, apellido, dni, correo);
        this.codigo = codigo;
        this.prestamos = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public void asignarCarnet(CarnetBiblioteca carnet) {
        this.carnet = carnet;
    }

    public CarnetBiblioteca getCarnet() {
        return carnet;
    }

    public void agregarPrestamo(Prestamo prestamo) {
        prestamos.add(prestamo);
    }


    public void consultarPrestamos() {

        if (prestamos.isEmpty()) {
            System.out.println("El usuario no tiene prestamos.");
        } else {
            System.out.println("\n--- LISTA DE PRESTAMOS ---");

            for (int i = 0; i < prestamos.size(); i++) {
                System.out.println("Numero: " + i);
                System.out.println(prestamos.get(i));
                System.out.println("--------------------");
            }
        }
    }


    public Prestamo buscarPrestamo(int numero) {
        if (numero >= 0 && numero < prestamos.size()) {
            return prestamos.get(numero);
        }

        return null;
    }
}
