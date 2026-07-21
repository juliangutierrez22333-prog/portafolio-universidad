package Biblioteca;

import java.util.Arrays;

public class Biblioteca {
    private Libro[] librosArreglo;      // arreglo de objetos Libro
    private String[][] estanterias;     // matriz 3x3 para ubicación física
    private ListaEnlazada usuarios;     // lista enlazada de usuarios
    private ArbolABB arbolLibros;       // árbol binario de búsqueda para catálogo
    private Pila pilaOperaciones;       // pila para registrar últimas operaciones
    private Cola colaReservas;          // cola para reservas de libros
    private int contadorLibros;

    public Biblioteca(int maxLibros) {
        librosArreglo = new Libro[maxLibros];
        estanterias = new String[3][3];
        usuarios = new ListaEnlazada();
        arbolLibros = new ArbolABB();
        pilaOperaciones = new Pila();
        colaReservas = new Cola();
        contadorLibros = 0;

        // Inicializar estanterías vacías
        for (int i = 0; i < 3; i++) {
            Arrays.fill(estanterias[i], "Vacío");
        }
    }

    // ============================
    //  REGISTRO DE LIBROS
    // ============================
    public void agregarLibro(Libro libro, int fila, int columna) {
        if (contadorLibros < librosArreglo.length) {
            librosArreglo[contadorLibros++] = libro;

            // insertar en el ABB
            arbolLibros.insertar(libro);

            // ubicar en la estantería 3x3
            if (fila >= 0 && fila < 3 && columna >= 0 && columna < 3) {
                estanterias[fila][columna] = libro.getTitulo();
            }

            pilaOperaciones.push("Registro de libro: " + libro.toString());
        }
    }

    public Libro buscarLibro(String idLibro) {
        return arbolLibros.buscar(idLibro);
    }

    public String mostrarLibros() {
        return arbolLibros.inorder();
    }

    // ============================
    //  USUARIOS
    // ============================
    public void registrarUsuario(Usuario usuario) {
        usuarios.agregar(usuario);
        pilaOperaciones.push("Registro de usuario: " 
                + usuario.getNombre() + " (" + usuario.getidUsuario() + ")");
    }

    public Usuario buscarUsuario(String idUsuario) {
        Object obj = usuarios.buscar(idUsuario);
        if (obj instanceof Usuario) {
            return (Usuario) obj;
        }
        return null;
    }

    public String mostrarUsuarios() {
        return usuarios.mostrar();
    }

    // ============================
    //  PRÉSTAMOS Y DEVOLUCIONES
    // ============================
    public boolean prestarLibro(String idLibro, String idUsuario) {
        Libro libro = buscarLibro(idLibro);
        if (libro == null) {
            pilaOperaciones.push("Intento de préstamo fallido: libro no encontrado (ID: " + idLibro + ")");
            return false;
        }

        Usuario usuario = buscarUsuario(idUsuario);
        if (usuario == null) {
            pilaOperaciones.push("Intento de préstamo fallido: usuario no encontrado (ID: " + idUsuario + ")");
            return false;
        }

        if (libro.isPrestado()) {
            // libro ya prestado: lo añadimos a la cola de reservas
            String reserva = "Reserva -> Libro " + idLibro + " reservado por usuario " + idUsuario;
            colaReservas.encolar(reserva);
            pilaOperaciones.push("Libro no disponible. Se agrega reserva a la cola: " + reserva);
            return false;
        }

        // préstamo exitoso
        libro.setPrestado(true);
        pilaOperaciones.push("Préstamo -> Libro " + idLibro + " prestado a usuario " + idUsuario);
        return true;
    }

    public boolean devolverLibro(String idLibro, String idUsuario) {
        Libro libro = buscarLibro(idLibro);
        if (libro == null) {
            pilaOperaciones.push("Intento de devolución fallido: libro no existe (ID: " + idLibro + ")");
            return false;
        }

        if (!libro.isPrestado()) {
            pilaOperaciones.push("Intento de devolución inválido: libro no estaba prestado (ID: " + idLibro + ")");
            return false;
        }

        libro.setPrestado(false);
        pilaOperaciones.push("Devolución -> Libro " + idLibro + " devuelto por usuario " + idUsuario);

       
        String reservaPendiente = colaReservas.desencolar();
        if (reservaPendiente != null) {
            pilaOperaciones.push("Atendiendo reserva pendiente desde la cola: " + reservaPendiente);
        }

        return true;
    }

    // ============================
    //  ESTANTERÍAS
    // ============================
    public String mostrarEstanterias() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                sb.append("[").append(estanterias[i][j]).append("] ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    // ============================
    //  PILA Y COLA
    // ============================
    public String mostrarOperaciones() {
        return pilaOperaciones.mostrar();
    }

    public String mostrarReservas() {
        return colaReservas.mostrar();
    }
}
