package Biblioteca;

public class Libro {
    private String titulo;
    private String autor;
    private String idLibro;
    private boolean prestado; 

    public Libro(String titulo, String autor, String idLibro) {
        this.titulo = titulo;
        this.autor = autor;
        this.idLibro = idLibro;
        this.prestado = false; 
    }

    public String getTitulo() { 
        return titulo; 
    }

    public String getAutor() { 
        return autor; 
    }

 
    public String getidLibro() { 
        return idLibro; 
    }

   
    public String getIdLibro() {
        return idLibro;
    }

    public boolean isPrestado() {
        return prestado;
    }

    public void setPrestado(boolean prestado) {
        this.prestado = prestado;
    }

    @Override
    public String toString() {
        String estado = prestado ? "PRESTADO" : "DISPONIBLE";
        return titulo + " - " + autor + " (ID del libro: " + idLibro + ", " + estado + ")";
    }
}
