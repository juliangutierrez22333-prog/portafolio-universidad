package app;

import modelo.*;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1) Crear usuarios y almacenarlos en un repositorio genérico
        Usuario est1 = new Estudiante("María Torres", "maria@utp.edu.pe", 18);
        Usuario est2 = new Estudiante("Carlos Pérez", "carlos@utp.edu.pe", 20);
        Usuario est3 = new Estudiante("Lucía Rojas", "lucia@utp.edu.pe", 16);

        Repositorio<Usuario> repoUsuarios = new Repositorio<>();
        repoUsuarios.agregar(est1);
        repoUsuarios.agregar(est2);
        repoUsuarios.agregar(est3);

        // 2) Crear libros y almacenarlos en un repositorio genérico
        Repositorio<Libro> repoLibros = new Repositorio<>();
        repoLibros.agregar(new LibroFisico("POO con Java", "César González"));
        repoLibros.agregar(new LibroDigital("Estructuras de Datos", "Ana Ramírez"));

        Usuario usuarioActivo = est1;  // usuario por defecto

        int opcion;
        do {
            System.out.println("\n--- BIBLIOTECA UNIVERSITARIA ---");
            System.out.println("Usuario activo: " + usuarioActivo.getNombre());
            System.out.println("1. Cambiar usuario");
            System.out.println("2. Ver usuarios registrados");
            System.out.println("3. Mostrar todos los libros");
            System.out.println("4. Buscar libro por título");
            System.out.println("5. Prestar libro");
            System.out.println("6. Reservar libro");
            System.out.println("7. Descargar libro digital");
            System.out.println("8. Registrar nuevo libro");
            System.out.println("9. Salir");
            System.out.print("Opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("\nSelecciona un usuario:");
                    for (int i = 0; i < repoUsuarios.obtenerTodos().size(); i++) {
                        System.out.printf("%d) %s%n",
                            i + 1, repoUsuarios.obtenerPorIndice(i).getNombre());
                    }
                    System.out.print("Elección: ");
                    int idx = scanner.nextInt() - 1;
                    scanner.nextLine();
                    if (idx >= 0 && idx < repoUsuarios.obtenerTodos().size()) {
                        usuarioActivo = repoUsuarios.obtenerPorIndice(idx);
                    } else {
                        System.out.println("Selección inválida.");
                    }
                    break;

                case 2:
                    System.out.println("\n--- USUARIOS ---");
                    for (Usuario u : repoUsuarios.obtenerTodos()) {
                        u.mostrarInfo();
                        System.out.println();
                    }
                    break;

                case 3:
                    System.out.println("\n--- LIBROS ---");
                    for (Libro l : repoLibros.obtenerTodos()) {
                        l.mostrarInfo();
                        // Si es digital, llamar a descargar()
                        if (l instanceof Digitalizable) {
                            ((Digitalizable) l).descargar();
                        }
                        System.out.println();
                    }
                    break;

                case 4:
                    System.out.print("Título a buscar: ");
                    String tq = scanner.nextLine();
                    boolean hallado = false;
                    for (Libro l : repoLibros.obtenerTodos()) {
                        if (l.getTitulo().equalsIgnoreCase(tq)) {
                            l.mostrarInfo();
                            hallado = true;
                        }
                    }
                    if (!hallado) {
                        System.out.println("No se encontró ese libro.");
                    }
                    break;

                case 5:
                    System.out.print("Título a prestar: ");
                    String tp = scanner.nextLine();
                    boolean marcado = false;
                    for (Libro l : repoLibros.obtenerTodos()) {
                        if (l.getTitulo().equalsIgnoreCase(tp)) {
                            marcado = true;
                            if (l.isDisponible()) {
                                Prestamo prest = new Prestamo(
                                    usuarioActivo.getNombre(),
                                    l.getTitulo(),
                                    LocalDate.now(),
                                    LocalDate.now().plusDays(7)
                                );
                                prest.prestar();
                                prest.mostrarInfo();
                                l.prestar();

                                usuarioActivo.realizarAccion();

                                ProcesadorEventos pe = new ProcesadorEventos();
                                pe.ejecutarEvento(usuarioActivo, l);
                            } else {
                                System.out.println("El libro no está disponible.");
                            }
                        }
                    }
                    if (!marcado) {
                        System.out.println("Libro no encontrado.");
                    }
                    break;

                case 6:
                    System.out.print("Título a reservar: ");
                    String tr = scanner.nextLine();
                    boolean reservado = false;
                    for (Libro l : repoLibros.obtenerTodos()) {
                        if (l.getTitulo().equalsIgnoreCase(tr)) {
                            reservado = true;
                            if (l instanceof Reservable) {
                                Reserva r = new Reserva(
                                    usuarioActivo.getNombre(),
                                    l.getTitulo(),
                                    LocalDate.now()
                                );
                                r.reservar();
                                r.mostrarInfo();

                                usuarioActivo.realizarAccion();

                                ProcesadorEventos pe2 = new ProcesadorEventos();
                                pe2.ejecutarEvento(usuarioActivo, l);
                            } else {
                                System.out.println("Este libro no soporta reserva.");
                            }
                        }
                    }
                    if (!reservado) {
                        System.out.println("Libro no encontrado.");
                    }
                    break;

                case 7:
                    System.out.print("Título a descargar: ");
                    String td = scanner.nextLine();
                    boolean descargado = false;
                    for (Libro l : repoLibros.obtenerTodos()) {
                        if (l.getTitulo().equalsIgnoreCase(td)
                         && l instanceof Digitalizable) {
                            ((Digitalizable) l).descargar();
                            descargado = true;
                        }
                    }
                    if (!descargado) {
                        System.out.println("No hay libro digital con ese título.");
                    }
                    break;

                case 8:
                    System.out.print("Nuevo título: ");
                    String nt = scanner.nextLine();
                    System.out.print("Nuevo autor: ");
                    String na = scanner.nextLine();
                    System.out.print("¿Digital? (s/n): ");
                    String d = scanner.nextLine();
                    if (d.equalsIgnoreCase("s")) {
                        repoLibros.agregar(new LibroDigital(nt, na));
                    } else {
                        repoLibros.agregar(new LibroFisico(nt, na));
                    }
                    System.out.println("Libro registrado.");
                    break;

                case 9:
                    System.out.println("¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 9);

        scanner.close();
    }
}
