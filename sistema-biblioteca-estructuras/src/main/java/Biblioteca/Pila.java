/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Biblioteca;

/**
 *
 * @author marti
 */
class NodoPila {
    String operacion;
    NodoPila siguiente;

    public NodoPila(String operacion) {
        this.operacion = operacion;
        this.siguiente = null;
    }
}

public class Pila {
    private NodoPila tope;

    public void push(String operacion) {
        NodoPila nuevo = new NodoPila(operacion);
        nuevo.siguiente = tope;
        tope = nuevo;
    }

    public String pop() {
        if (tope == null) return null;
        String operacion = tope.operacion;
        tope = tope.siguiente;
        return operacion;
    }

    public String mostrar() {
        StringBuilder sb = new StringBuilder();
        NodoPila actual = tope;
        while (actual != null) {
            sb.append(actual.operacion).append("\n");
            actual = actual.siguiente;
        }
        return sb.toString();
    }
}
