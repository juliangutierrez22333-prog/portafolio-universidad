
package Biblioteca;

class NodoArbol {
    Libro libro;
    NodoArbol izquierdo, derecho;

    public NodoArbol(Libro libro) {
        this.libro = libro;
        izquierdo = derecho = null;
    }
}

public class ArbolABB {
    private NodoArbol raiz;

    public void insertar(Libro libro) {
        raiz = insertarRec(raiz, libro);
    }

    private NodoArbol insertarRec(NodoArbol nodo, Libro libro) {
        if (nodo == null) return new NodoArbol(libro);
        if (libro.getidLibro().compareTo(nodo.libro.getidLibro()) < 0) {
            nodo.izquierdo = insertarRec(nodo.izquierdo, libro);
        } else {
            nodo.derecho = insertarRec(nodo.derecho, libro);
        }
        return nodo;
    }

    public Libro buscar(String idLibro) {
        return buscarRec(raiz, idLibro);
    }

    private Libro buscarRec(NodoArbol nodo, String idLibro) {
        if (nodo == null) return null;
        if (idLibro.equals(nodo.libro.getidLibro())) return nodo.libro;
        return idLibro.compareTo(nodo.libro.getidLibro()) < 0 
              ? buscarRec(nodo.izquierdo, idLibro) : buscarRec(nodo.derecho,
                      idLibro);
    }

    public String inorder() {  
        StringBuilder sb = new StringBuilder();
        inorderRec(raiz, sb);
        return sb.toString();
    }

    private void inorderRec(NodoArbol nodo, StringBuilder sb) {
        if (nodo != null) {
            inorderRec(nodo.izquierdo, sb);
            sb.append(nodo.libro.toString()).append("\n");
            inorderRec(nodo.derecho, sb);
        }
    }
}
