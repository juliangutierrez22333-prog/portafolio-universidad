package modelo;

import java.time.LocalDate;

public class Prestamo {
    private String nombreUsuario;
    private String tituloLibro;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;

    public Prestamo(String nombreUsuario, String tituloLibro, LocalDate fechaPrestamo, LocalDate fechaDevolucion) {
        this.nombreUsuario = nombreUsuario;
        this.tituloLibro = tituloLibro;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
    }

    public void prestar() {
        System.out.println("Prestando el libro '" + tituloLibro + "' a " + nombreUsuario);
    }

    public void mostrarInfo() {
        System.out.println("Usuario: " + nombreUsuario +
                           ", Libro: " + tituloLibro +
                           ", Fecha de préstamo: " + fechaPrestamo +
                           ", Fecha de devolución: " + fechaDevolucion);
    }
}
