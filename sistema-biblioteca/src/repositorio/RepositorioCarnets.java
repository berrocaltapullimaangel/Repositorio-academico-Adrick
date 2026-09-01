package repositorio;

import java.util.HashMap;
import java.util.Map;

import modelo.CarnetBiblioteca;

public class RepositorioCarnets {

    private Map<String, CarnetBiblioteca> carnets;

    public RepositorioCarnets() {
        carnets = new HashMap<>();
    }

    public void registrar(String codigoUsuario, CarnetBiblioteca carnet) {

        if (carnets.containsKey(codigoUsuario)) {
            System.out.println("El usuario ya tiene un carnet.");
            return;
        }

        carnets.put(codigoUsuario, carnet);
        System.out.println("Carnet registrado correctamente.");
    }

    public CarnetBiblioteca buscar(String codigoUsuario) {
        return carnets.get(codigoUsuario);
    }

    public void activar(String codigoUsuario) {

        CarnetBiblioteca carnet = buscar(codigoUsuario);

        if (carnet != null) {
            carnet.activar();
            System.out.println("Carnet activado.");
        } else {
            System.out.println("Carnet no encontrado.");
        }
    }

    public void desactivar(String codigoUsuario) {

        CarnetBiblioteca carnet = buscar(codigoUsuario);

        if (carnet != null) {
            carnet.desactivar();
            System.out.println("Carnet desactivado.");
        } else {
            System.out.println("Carnet no encontrado.");
        }
    }
}
