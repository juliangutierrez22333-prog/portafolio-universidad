# 📖 Biblioteca POO

Sistema de biblioteca universitaria por consola centrado en las **buenas prácticas de la
Programación Orientada a Objetos**: herencia, polimorfismo, interfaces y genéricos.

## 🖥️ Ejemplo de ejecución

![Ejemplo de ejecución de Biblioteca POO](./docs/ejemplo-ejecucion.png)

> Sesión de ejemplo: se listan los libros (físico y digital), se descarga el libro
> digital y se presta el físico, mostrando el polimorfismo y el uso de `LocalDate`.

## ✨ Características

- Menú interactivo por consola para gestionar usuarios y libros.
- **Préstamos** con fecha de inicio y devolución (`LocalDate`).
- **Reservas** solo para libros que implementan la interfaz `Reservable`.
- **Descarga** solo para libros que implementan la interfaz `Digitalizable`.
- **Repositorio genérico** reutilizable para cualquier tipo de entidad.

## 🧠 Conceptos de POO aplicados

| Concepto | Dónde se ve |
|----------|-------------|
| **Herencia** | `LibroFisico` y `LibroDigital` extienden `Libro`; `Estudiante` extiende `Usuario` |
| **Polimorfismo** | Recorrido de `Libro` llamando a `mostrarInfo()` según el tipo real |
| **Interfaces** | `Digitalizable`, `Reservable` |
| **Genéricos** | `Repositorio<T>` almacena usuarios o libros indistintamente |
| **Abstracción** | Clases y comportamientos comunes centralizados |

## 🚀 Cómo ejecutarlo

Proyecto **NetBeans / Apache Ant**. Desde la carpeta del proyecto:

```bash
ant run
```

O ábrelo en NetBeans y ejecuta la clase `app.Main`.

## 🗂️ Estructura

```
src/
├── app/
│   └── Main.java           # Menú interactivo (punto de entrada)
└── modelo/
    ├── Libro.java          # Clase base
    ├── LibroFisico.java    # Herencia
    ├── LibroDigital.java   # Herencia + Digitalizable
    ├── Usuario.java        # Clase base
    ├── Estudiante.java     # Herencia
    ├── Repositorio.java    # Genéricos <T>
    ├── Prestamo.java
    ├── Reserva.java
    ├── Digitalizable.java  # Interfaz
    └── Reservable.java     # Interfaz
```
