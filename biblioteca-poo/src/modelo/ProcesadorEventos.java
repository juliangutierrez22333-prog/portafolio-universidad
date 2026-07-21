package modelo;

public class ProcesadorEventos {

    public interface Alerta {
        void mostrarMensaje(String mensaje);
    }

    public void ejecutarEvento(Usuario usuario, Libro libro) {
        usuario.realizarAccion();
        libro.mostrarInfo();

        // Clase anónima para mostrar una alerta personalizada
        Alerta alerta = new Alerta() {
            @Override
            public void mostrarMensaje(String mensaje) {
                System.out.println("⚠ ALERTA: " + mensaje);
            }
        };

        if (!libro.isDisponible()) {
            alerta.mostrarMensaje("El libro ya fue prestado o reservado.");
        } else {
            alerta.mostrarMensaje("El libro está disponible para el usuario.");
        }
    }
}
