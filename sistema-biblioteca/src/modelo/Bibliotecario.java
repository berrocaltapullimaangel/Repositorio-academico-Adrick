package modelo;

import java.util.List;
import repositorio.Repositorio;

public class Bibliotecario extends Persona {

    private String codigoEmpleado;

    public Bibliotecario(int id, String nombre, String apellido,
                         String dni, String correo, String codigoEmpleado) {

        super(id, nombre, apellido, dni, correo);
        this.codigoEmpleado = codigoEmpleado;
    }

    public String getCodigoEmpleado() {
        return codigoEmpleado;
    }

    public void registrarMaterial(Repositorio<Material> repositorio,
                                  Material material) {

        repositorio.agregar(material);
        System.out.println("Material registrado correctamente.");
    }

    public void listarMateriales(Repositorio<Material> repositorio) {

        List<Material> materiales = repositorio.listar();

        for (Material material : materiales) {
            material.mostrarDetalle();
            System.out.println("--------------------");
        }
    }
}
