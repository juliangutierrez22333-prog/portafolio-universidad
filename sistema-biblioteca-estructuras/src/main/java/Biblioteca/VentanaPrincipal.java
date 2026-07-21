package Biblioteca;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private Biblioteca biblioteca;
    private JTextArea areaSalida;

    public VentanaPrincipal() {
        biblioteca = new Biblioteca(50); // capacidad máxima de libros
        configurarVentana();
        inicializarComponentes();
    }

    private void configurarVentana() {
        setTitle("Sistema de Biblioteca");
        setSize(700, 400);
        setLocationRelativeTo(null); // centrar
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
    }

    private void inicializarComponentes() {
        // Panel de botones
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(3, 2, 10, 10));

        JButton btnRegistrarLibro = new JButton("Registrar libro");
        JButton btnRegistrarUsuario = new JButton("Registrar usuario");
        JButton btnPrestarLibro = new JButton("Prestar libro");
        JButton btnDevolverLibro = new JButton("Devolver libro");
        JButton btnMostrarLibros = new JButton("Mostrar libros");
        JButton btnMostrarUsuarios = new JButton("Mostrar usuarios");

        panelBotones.add(btnRegistrarLibro);
        panelBotones.add(btnRegistrarUsuario);
        panelBotones.add(btnPrestarLibro);
        panelBotones.add(btnDevolverLibro);
        panelBotones.add(btnMostrarLibros);
        panelBotones.add(btnMostrarUsuarios);

        add(panelBotones, BorderLayout.CENTER);

        // Área de salida
        areaSalida = new JTextArea();
        areaSalida.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaSalida);
        add(scroll, BorderLayout.SOUTH);

        // ===== ACCIONES =====

        // Registrar libro
        btnRegistrarLibro.addActionListener(e -> {
            String titulo = JOptionPane.showInputDialog(this, "Título del libro:");
            if (titulo == null || titulo.isBlank()) return;

            String autor = JOptionPane.showInputDialog(this, "Autor del libro:");
            if (autor == null || autor.isBlank()) return;

            String id = JOptionPane.showInputDialog(this, "ID del libro:");
            if (id == null || id.isBlank()) return;

            // posición en estantería (0–2)
            String filaStr = JOptionPane.showInputDialog(this, "Fila en estantería (0-2):");
            String colStr  = JOptionPane.showInputDialog(this, "Columna en estantería (0-2):");
            try {
                int fila = Integer.parseInt(filaStr);
                int col = Integer.parseInt(colStr);
                Libro libro = new Libro(titulo, autor, id);
                biblioteca.agregarLibro(libro, fila, col);
                escribirLinea("Libro registrado: " + libro);
            } catch (NumberFormatException ex) {
                mostrarError("Fila y columna deben ser números enteros.");
            }
        });

        // Registrar usuario
        btnRegistrarUsuario.addActionListener(e -> {
            String nombre = JOptionPane.showInputDialog(this, "Nombre del usuario:");
            if (nombre == null || nombre.isBlank()) return;

            String id = JOptionPane.showInputDialog(this, "ID del usuario:");
            if (id == null || id.isBlank()) return;

            Usuario usuario = new Usuario(nombre, id);
            biblioteca.registrarUsuario(usuario);
            escribirLinea("Usuario registrado: " + nombre + " (" + id + ")");
        });

        // Prestar libro
        btnPrestarLibro.addActionListener(e -> {
            String idLibro = JOptionPane.showInputDialog(this, "ID del libro a prestar:");
            if (idLibro == null || idLibro.isBlank()) return;

            String idUsuario = JOptionPane.showInputDialog(this, "ID del usuario:");
            if (idUsuario == null || idUsuario.isBlank()) return;

            boolean ok = biblioteca.prestarLibro(idLibro, idUsuario);
            if (ok) {
                escribirLinea("Préstamo exitoso. Libro " + idLibro + " prestado a " + idUsuario);
            } else {
                escribirLinea("No se pudo prestar el libro. Puede que esté prestado o que se haya agregado a reservas.");
            }
        });

        // Devolver libro
        btnDevolverLibro.addActionListener(e -> {
            String idLibro = JOptionPane.showInputDialog(this, "ID del libro a devolver:");
            if (idLibro == null || idLibro.isBlank()) return;

            String idUsuario = JOptionPane.showInputDialog(this, "ID del usuario que devuelve:");
            if (idUsuario == null || idUsuario.isBlank()) return;

            boolean ok = biblioteca.devolverLibro(idLibro, idUsuario);
            if (ok) {
                escribirLinea("Devolución registrada del libro " + idLibro + " por " + idUsuario);
            } else {
                escribirLinea("No se pudo registrar la devolución (revisar si el libro estaba prestado).");
            }
        });

        // Mostrar libros
        btnMostrarLibros.addActionListener(e -> {
            escribirLinea("=== Libros (inorden ABB) ===");
            escribirLinea(biblioteca.mostrarLibros());
        });

        // Mostrar usuarios
        btnMostrarUsuarios.addActionListener(e -> {
            escribirLinea("=== Usuarios ===");
            escribirLinea(biblioteca.mostrarUsuarios());
        });
    }

    private void escribirLinea(String texto) {
        areaSalida.append(texto + "\n");
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
