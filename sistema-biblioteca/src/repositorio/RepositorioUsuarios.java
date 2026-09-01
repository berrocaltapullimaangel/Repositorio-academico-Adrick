package repositorio;

import java.util.ArrayList;
import java.util.List;
import modelo.Usuario;

public class RepositorioUsuarios {

    private List<Usuario> usuarios;

    public RepositorioUsuarios() {
        usuarios = new ArrayList<>();
    }

    public void agregar(Usuario usuario) {

        if (buscar(usuario.getCodigo()) != null) {
            System.out.println("Ya existe un usuario con ese codigo.");
            return;
        }

        usuarios.add(usuario);
        System.out.println("Usuario registrado correctamente.");
    }

    public Usuario buscar(String codigo) {

        for (Usuario usuario : usuarios) {
            if (usuario.getCodigo().equals(codigo)) {
                return usuario;
            }
        }

        return null;
    }

    public List<Usuario> listar() {
        return new ArrayList<>(usuarios);
    }
}
