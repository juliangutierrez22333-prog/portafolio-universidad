/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Biblioteca;

/**
 *
 * @author marti
 */
class Nodo {
    Object dato; 
    Nodo siguiente;

    public Nodo(Object dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}

public class ListaEnlazada {
    private Nodo cabeza;

    public void agregar(Object dato) {
        Nodo nuevo = new Nodo(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
    }

    public Object buscar(String idUsuario) { 
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.dato instanceof Usuario && ((Usuario) actual.dato).getidUsuario().equals(idUsuario)) {
                return actual.dato;
            }
            actual = actual.siguiente;
        }
        return null;
    }

    public String mostrar() {
        StringBuilder sb = new StringBuilder();
        Nodo actual = cabeza;
        while (actual != null) {
            sb.append(actual.dato.toString()).append("\n");
            actual = actual.siguiente;
        }
        return sb.toString();
    }
}
