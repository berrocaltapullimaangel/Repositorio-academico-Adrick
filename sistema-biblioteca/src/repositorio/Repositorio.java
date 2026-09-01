package repositorio;

import interfaces.Buscable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import modelo.Material;

public class Repositorio<T extends Material> implements Buscable<T> {

    private Map<String, T> elementos;

    public Repositorio() {
        elementos = new HashMap<>();
    }

    public void agregar(T elemento) {

        if (elementos.containsKey(elemento.getCodigo())) {
            System.out.println("Ya existe un material con ese codigo.");
            return;
        }

        elementos.put(elemento.getCodigo(), elemento);
        System.out.println("Material registrado correctamente.");
    }

    public void eliminar(String codigo) {
        elementos.remove(codigo);
    }

    public List<T> listar() {
        return new ArrayList<>(elementos.values());
    }

    @Override
    public List<T> buscar(String texto) {

        List<T> resultados = new ArrayList<>();

        for (T elemento : elementos.values()) {
            if (elemento.getTitulo().toLowerCase()
                    .contains(texto.toLowerCase())) {

                resultados.add(elemento);
            }
        }

        return resultados;
    }
}
