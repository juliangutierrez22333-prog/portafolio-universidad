package modelo;

public class LibroFisico extends Libro implements Reservable {

    public LibroFisico(String titulo, String autor) {
        super(titulo, autor);
    }

    @Override
    public void reservar() {
        if (disponible) {
            System.out.println("Libro físico '" + titulo + "' ha sido reservado.");
            disponible = false;
        } else {
            System.out.println("El libro físico '" + titulo + "' no está disponible para reserva.");
        }
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Tipo: Físico");
    }
}
