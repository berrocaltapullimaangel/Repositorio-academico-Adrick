import java.time.LocalDate;
import java.util.Scanner;
import modelo.*;
import repositorio.Repositorio;
import repositorio.RepositorioAutores;
import repositorio.RepositorioCarnets;
import repositorio.RepositorioUsuarios;
import servicio.ServicioPrestamo;

public class App {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        Repositorio<Material> repositorio = new Repositorio<>();
        RepositorioUsuarios repositorioUsuarios = new RepositorioUsuarios();
        ServicioPrestamo servicio = new ServicioPrestamo();
        RepositorioAutores repositorioAutores = new RepositorioAutores();
        RepositorioCarnets repositorioCarnets = new RepositorioCarnets();

        Bibliotecario bibliotecario = new Bibliotecario(
                1, "Carlos", "Perez",
                "12345678", "carlos@gmail.com", "B001"
        );

        int opcion;

        do {
            System.out.println("\n===== SISTEMA DE BIBLIOTECA =====");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Registrar libro");
            System.out.println("3. Registrar revista");
            System.out.println("4. Listar materiales");
            System.out.println("5. Buscar material");
            System.out.println("6. Registrar prestamo");
            System.out.println("7. Consultar prestamos");
            System.out.println("8. Registrar devolucion");
            System.out.println("9. Listar usuarios");
            System.out.println("10. Registrar autor");
            System.out.println("11. Asociar autor a libro");
            System.out.println("12. Registrar carnet");
            System.out.println("13. Consultar carnet");
            System.out.println("14. Activar carnet");
            System.out.println("15. Desactivar carnet");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Codigo del usuario: ");
                    String codigoUsuario = teclado.nextLine();

                    System.out.print("Nombre: ");
                    String nombre = teclado.nextLine();

                    System.out.print("Apellido: ");
                    String apellido = teclado.nextLine();

                    System.out.print("DNI: ");
                    String dni = teclado.nextLine();

                    System.out.print("Correo: ");
                    String correo = teclado.nextLine();

                    Usuario usuario = new Usuario(
                            repositorioUsuarios.listar().size() + 1,
                            nombre, apellido, dni, correo, codigoUsuario
                    );

                    repositorioUsuarios.agregar(usuario);
                    break;

                case 2:
                    System.out.print("Codigo del libro: ");
                    String codigoLibro = teclado.nextLine();

                    System.out.print("Titulo: ");
                    String tituloLibro = teclado.nextLine();

                    System.out.print("Anio: ");
                    int anioLibro = teclado.nextInt();
                    teclado.nextLine();

                    System.out.print("ISBN: ");
                    String isbn = teclado.nextLine();

                    System.out.print("Categoria: ");
                    String categoria = teclado.nextLine();

                    Libro libro = new Libro(
                            codigoLibro, tituloLibro, anioLibro,
                            isbn, categoria
                    );

                    bibliotecario.registrarMaterial(repositorio, libro);
                    break;

                case 3:
                    System.out.print("Codigo de la revista: ");
                    String codigoRevista = teclado.nextLine();

                    System.out.print("Titulo: ");
                    String tituloRevista = teclado.nextLine();

                    System.out.print("Anio: ");
                    int anioRevista = teclado.nextInt();

                    System.out.print("Numero de edicion: ");
                    int edicion = teclado.nextInt();
                    teclado.nextLine();

                    Revista revista = new Revista(
                            codigoRevista, tituloRevista, anioRevista,
                            edicion, LocalDate.now()
                    );

                    bibliotecario.registrarMaterial(repositorio, revista);
                    break;

                case 4:
                    bibliotecario.listarMateriales(repositorio);
                    break;

                case 5:
                    System.out.print("Titulo a buscar: ");
                    String busqueda = teclado.nextLine();

                    for (Material material : repositorio.buscar(busqueda)) {
                        material.mostrarDetalle();
                    }
                    break;


                case 6:
                    System.out.print("Codigo del usuario: ");
                    String codigoUsuarioPrestamo = teclado.nextLine();

                    Usuario usuarioPrestamo =
                        repositorioUsuarios.buscar(codigoUsuarioPrestamo);

                    if (usuarioPrestamo == null) {
                        System.out.println("Usuario no encontrado.");
                        break;
                    }

                    CarnetBiblioteca carnetUsuario =
                        repositorioCarnets.buscar(codigoUsuarioPrestamo);

                    if (carnetUsuario == null || !carnetUsuario.isEstado()) {
                        System.out.println("El usuario no tiene un carnet activo.");
                        break;
                    }

                    System.out.print("Codigo del material: ");
                    String codigoMaterial = teclado.nextLine();

                    Material materialEncontrado = null;

                    for (Material material : repositorio.listar()) {
                        if (material.getCodigo().equals(codigoMaterial)) {
                            materialEncontrado = material;
                            break;
                        }
                    }

                    if (materialEncontrado != null) {
                        servicio.registrarPrestamo(
                            usuarioPrestamo, materialEncontrado
                        );
                    } else {
                        System.out.println("Material no encontrado.");
                    }
                    break;


                case 7:
                    System.out.print("Codigo del usuario: ");
                    String codigoConsulta = teclado.nextLine();

                    Usuario usuarioConsulta =
                            repositorioUsuarios.buscar(codigoConsulta);

                    if (usuarioConsulta != null) {
                        usuarioConsulta.consultarPrestamos();
                    } else {
                        System.out.println("Usuario no encontrado.");
                    }
                    break;

                case 8:
                    System.out.print("Codigo del usuario: ");
                    String codigoDevolucion = teclado.nextLine();

                    Usuario usuarioDevolucion =
                            repositorioUsuarios.buscar(codigoDevolucion);

                    if (usuarioDevolucion == null) {
                        System.out.println("Usuario no encontrado.");
                        break;
                    }

                    usuarioDevolucion.consultarPrestamos();

                    System.out.print("Numero del prestamo: ");
                    int numero = teclado.nextInt();
                    teclado.nextLine();

                    Prestamo prestamo =
                            usuarioDevolucion.buscarPrestamo(numero);

                    servicio.registrarDevolucion(prestamo);
                    break;

                case 9:
                    System.out.println("\n--- USUARIOS REGISTRADOS ---");

                    for (Usuario u : repositorioUsuarios.listar()) {
                        System.out.println(
                                u.getCodigo() + " - " + u.getNombre()
                        );
                    }
                    break;


                case 10:
                    System.out.print("ID del autor: ");
                    int idAutor = teclado.nextInt();
                    teclado.nextLine();

                    System.out.print("Nombre del autor: ");
                    String nombreAutor = teclado.nextLine();

                    System.out.print("Nacionalidad: ");
                    String nacionalidad = teclado.nextLine();

                    Autor autor = new Autor(
                        idAutor, nombreAutor, nacionalidad
                    );

                    repositorioAutores.agregar(autor);
                    break;

                case 11:
                    System.out.print("Codigo del libro: ");
                    String codigoLibroAutor = teclado.nextLine();

                    Libro libroAutor = null;

                    for (Material material : repositorio.listar()) {
                        if (material instanceof Libro
                            && material.getCodigo().equals(codigoLibroAutor)) {
                        libroAutor = (Libro) material;
                        break;
                        }
                    }

                    if (libroAutor == null) {
                        System.out.println("Libro no encontrado.");
                        break;
                    }

                    System.out.print("ID del autor: ");
                    int idAutorBuscar = teclado.nextInt();
                    teclado.nextLine();

                    Autor autorBuscar = repositorioAutores.buscar(idAutorBuscar);

                    if (autorBuscar != null) {
                        libroAutor.agregarAutor(autorBuscar);
                        System.out.println("Autor asociado correctamente.");
                    } else {
                        System.out.println("Autor no encontrado.");
                    }
                    break;

                case 12:
                    System.out.print("Codigo del usuario: ");
                    String codigoCarnet = teclado.nextLine();

                    Usuario usuarioCarnet =
                        repositorioUsuarios.buscar(codigoCarnet);

                    if (usuarioCarnet == null) {
                        System.out.println("Usuario no encontrado.");
                        break;
                    }

                    System.out.print("Codigo del carnet: ");
                    String codigoNuevoCarnet = teclado.nextLine();

                    CarnetBiblioteca carnet = new CarnetBiblioteca(
                        codigoNuevoCarnet, LocalDate.now()
                    );

                    repositorioCarnets.registrar(codigoCarnet, carnet);

                    if (repositorioCarnets.buscar(codigoCarnet) == carnet) {
                        usuarioCarnet.asignarCarnet(carnet);
                    }
                    break;

                case 13:
                    System.out.print("Codigo del usuario: ");
                    String codigoConsultaCarnet = teclado.nextLine();

                    CarnetBiblioteca carnetConsulta =
                        repositorioCarnets.buscar(codigoConsultaCarnet);

                    if (carnetConsulta != null) {
                        System.out.println("Carnet encontrado.");
                        System.out.println("Estado: " +
                                (carnetConsulta.isEstado() ? "Activo" : "Inactivo"));
                    } else {
                        System.out.println("El usuario no tiene carnet.");
                    }
                    break;

                case 14:
                    System.out.print("Codigo del usuario: ");
                    String codigoActivar = teclado.nextLine();

                    repositorioCarnets.activar(codigoActivar);

                    break;

                case 15:
                    System.out.print("Codigo del usuario: ");
                    String codigoDesactivar = teclado.nextLine();

                    repositorioCarnets.desactivar(codigoDesactivar);

                    break;


                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);

        teclado.close();
    }
}
