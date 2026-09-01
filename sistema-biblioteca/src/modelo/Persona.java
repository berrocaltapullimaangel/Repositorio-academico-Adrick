package modelo;

public class Persona {

    protected int id;
    protected String nombre;
    protected String apellido;
    protected String dni;
    protected String correo;

    public Persona(int id, String nombre, String apellido,
                   String dni, String correo) {

        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.correo = correo;
    }

    public String getNombre() {
        return nombre;
    }
}
