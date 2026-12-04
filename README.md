# Actividad 4 — Programación Orientada a Objetos (2026-2S)

**Universidad Nacional de Colombia — Sede Medellín**  
**Facultad de Minas**  
**Programa:** Ingeniería de Sistemas e Informática  
**Asignatura:** Programación Orientada a Objetos  
**Docente:** Walter Hugo Arboleda Mazo  
**Estudiante:** Samuel David Yepes Zambrano  
**Texto guía:** *Ejercicios de Programación Orientada a Objetos con Java y UML* — Leonardo Bermón Angarita

---

## Descripción general

Repositorio correspondiente a la **Actividad 4** del curso de Programación Orientada a Objetos (2026-2S), enfocada en el manejo de excepciones, validaciones y lectura de archivos en Java mediante **Interfaz Gráfica de Usuario (GUI)** con Swing[cite: 1, 2, 4, 5, 7].

---

## Ejercicios incluidos

* **Ejercicio 1 (`Ejercicio1`):** Excepciones en Java, bloques `try-catch-finally` y lanzamiento/captura de excepciones desde un constructor mediante interfaz gráfica (`VentanaEjercicio1`)[cite: 1, 2].
* **Ejercicio 2 (`Ejercicio2`):** Gestión de vendedor con validación de edad (`Vendedor`) e implementación de tabla ASCII con métodos `get` y `set` y excepciones personalizadas (`VentanaEjercicio2`)[cite: 1, 3].
* **Ejercicio 3 (`Ejercicio3`):** Operaciones matemáticas (`CalculosNumericos`) incluyendo logaritmo neperiano, raíz cuadrada, pendiente de una recta, punto medio, raíces de ecuación cuadrática y conversión de base 10 a base $b$ con manejo de excepciones y GUI (`VentanaEjercicio3`)[cite: 1, 4].
* **Ejercicio 4 (`Ejercicio4`):** Administración de equipo de maratón de programación (`EquipoMaratonProgramacion` y `Programador`) y validación de contraseñas con confirmación mediante interfaz gráfica (`VentanaEjercicio4`)[cite: 1, 5].
* **Ejercicio 5 (`Ejercicio5`):** Lectura de archivos de texto (`LectorArchivo`) mostrando el contenido original o convertido a mayúsculas con manejo de `IOException` y selector de archivos en GUI (`VentanaEjercicio5`)[cite: 1, 7].

---

## Ejecución

1. Compila las clases de cada paquete desde la carpeta de fuentes:
   ```bash
   javac -d out src/Ejercicio1/*.java src/Ejercicio2/*.java src/Ejercicio3/*.java src/Ejercicio4/*.java src/Ejercicio5/*.java
