package modelo;

public class LibroDigital extends Libro implements Digitalizable {

    public LibroDigital(String titulo, String autor) {
        super(titulo, autor);
    }

    @Override
    public void descargar() {
        System.out.println("Descargando el libro digital '" + titulo + "'.");
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Tipo: Digital");
    }
}
