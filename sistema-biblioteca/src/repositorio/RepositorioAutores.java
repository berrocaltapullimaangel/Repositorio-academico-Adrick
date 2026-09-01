package repositorio;

import java.util.ArrayList;
import java.util.List;
import modelo.Autor;

public class RepositorioAutores {

    private List<Autor> autores;

    public RepositorioAutores() {
        autores = new ArrayList<>();
    }

    public void agregar(Autor autor) {

        if (buscar(autor.getId()) != null) {
            System.out.println("Ya existe un autor con ese ID.");
            return;
        }

        autores.add(autor);
        System.out.println("Autor registrado correctamente.");
    }

    public Autor buscar(int id) {

        for (Autor autor : autores) {
            if (autor.getId() == id) {
                return autor;
            }
        }

        return null;
    }

    public List<Autor> listar() {
        return new ArrayList<>(autores);
    }
}
