package modelo;

import java.util.ArrayList;
import java.util.List;

public class Repositorio<T> {
    private List<T> elementos;

    public Repositorio() {
        this.elementos = new ArrayList<>();
    }

    public void agregar(T elemento) {
        elementos.add(elemento);
    }

    public List<T> obtenerTodos() {
        return elementos;
    }

    public T obtenerPorIndice(int index) {
        if (index >= 0 && index < elementos.size()) {
            return elementos.get(index);
        }
        return null;
    }

    public boolean eliminar(T elemento) {
        return elementos.remove(elemento);
    }
}
