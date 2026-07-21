# 📚 Sistema de Biblioteca con Estructuras de Datos

Sistema de gestión de biblioteca que implementa **estructuras de datos programadas desde cero**
(sin usar las de la librería estándar de Java) y una interfaz gráfica en Swing.

## 🖼️ Vista previa

![Interfaz del Sistema de Biblioteca](./docs/captura-interfaz.png)

> La ventana muestra el catálogo recorrido *inorden* desde el ABB (ordenado por ID),
> la matriz 3×3 de estanterías y el historial de operaciones apiladas (LIFO).

## ✨ Características

- **Registro de libros** ubicados en una matriz 3×3 que simula estanterías físicas.
- **Catálogo** gestionado con un **Árbol Binario de Búsqueda (ABB)** con recorrido *inorder*.
- **Préstamos y devoluciones** con validaciones.
- **Reservas** gestionadas mediante una **Cola (FIFO)**: si un libro está prestado, el usuario entra en cola.
- **Historial de operaciones** mediante una **Pila (LIFO)**.
- **Usuarios** almacenados en una **Lista Enlazada** propia.
- **Interfaz gráfica** en Java Swing (`VentanaPrincipal`).

## 🧩 Estructuras de datos implementadas

| Clase | Estructura | Uso |
|-------|-----------|-----|
| `ArbolABB` | Árbol binario de búsqueda | Catálogo de libros |
| `Pila` | Pila (LIFO) | Historial de operaciones |
| `Cola` | Cola (FIFO) | Reservas de libros |
| `ListaEnlazada` | Lista enlazada | Registro de usuarios |

## 🚀 Cómo ejecutarlo

Proyecto **Maven**. Desde la carpeta del proyecto:

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="Biblioteca.Main"
```

O ábrelo directamente en NetBeans / IntelliJ y ejecuta la clase `Main`.

## 🗂️ Estructura

```
src/main/java/Biblioteca/
├── Main.java             # Punto de entrada
├── Biblioteca.java       # Lógica central del sistema
├── VentanaPrincipal.java # Interfaz gráfica (Swing)
├── ArbolABB.java         # Árbol binario de búsqueda
├── ListaEnlazada.java    # Lista enlazada
├── Pila.java             # Pila
├── Cola.java             # Cola
├── Libro.java            # Modelo Libro
└── Usuario.java          # Modelo Usuario
```
