# 🧪 Ejercicios de Java y POO

Ejercicios pequeños realizados en clase para practicar conceptos concretos de
Programación Orientada a Objetos en Java. Cada carpeta es un proyecto independiente
(NetBeans / Ant).

## 📁 Contenido

### `pregunta5` — Herencia
Jerarquía de expedientes: `Expediente` como clase base, con `ExpedienteQueja` y
`ExpedienteTransparencia` como subclases. Practica herencia y especialización.

![Ejecución de pregunta5](./docs/pregunta5.png)

### `abstracto-empleados` — Clases abstractas
Clase abstracta `Empleado` con el método abstracto `obtenerSalario()`, implementado
de forma distinta por `EmpAsalariado` y `EmpComision`. Incluye manejo de excepciones
para calcular el empleado con mayor salario.

![Ejecución de abstracto-empleados](./docs/abstracto-empleados.png)

### `generalizar` — Generalización
Ejercicio corto sobre cómo generalizar comportamiento común de clases (`Deportista`).
Contiene solo definiciones de clases (sin `main`), por lo que no produce salida por consola.

## 🚀 Cómo ejecutarlos

Cada ejercicio es un proyecto de NetBeans. Ábrelo en el IDE y ejecuta su clase `main`,
o desde la carpeta del ejercicio:

```bash
ant run
```
