package interfaces;

import java.util.List;

public interface Buscable<T> {

    List<T> buscar(String texto);
}
