package modelo;

import java.time.LocalDate;

public class Reserva {
    private String nombreUsuario;
    private String tituloLibro;
    private LocalDate fechaReserva;

    public Reserva(String nombreUsuario, String tituloLibro, LocalDate fechaReserva) {
        this.nombreUsuario = nombreUsuario;
        this.tituloLibro = tituloLibro;
        this.fechaReserva = fechaReserva;
    }

    public void reservar() {
        System.out.println("Reservando el libro '" + tituloLibro + "' para " + nombreUsuario);
    }

    public void mostrarInfo() {
        System.out.println("Usuario: " + nombreUsuario +
                           ", Libro: " + tituloLibro +
                           ", Fecha de reserva: " + fechaReserva);
    }
}
