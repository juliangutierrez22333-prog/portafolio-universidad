
package Biblioteca;



class NodoCola {
    String reserva; 
    NodoCola siguiente;

    public NodoCola(String reserva) {
        this.reserva = reserva;
        this.siguiente = null;
    }
}

public class Cola {
    private NodoCola frente;
    private NodoCola fin;

    public void encolar(String reserva) {
        NodoCola nuevo = new NodoCola(reserva);
        if (fin == null) {
            frente = fin = nuevo;
        } else {
            fin.siguiente = nuevo;
            fin = nuevo;
        }
    }

    public String desencolar() {
        if (frente == null) return null;
        String reserva = frente.reserva;
        frente = frente.siguiente;
        if (frente == null) fin = null;
        return reserva;
    }

    public String mostrar() {
        StringBuilder sb = new StringBuilder();
        NodoCola actual = frente;
        while (actual != null) {
            sb.append(actual.reserva).append("\n");
            actual = actual.siguiente;
        }
        return sb.toString();
    }
}
