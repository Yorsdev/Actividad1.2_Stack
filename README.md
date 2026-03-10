# Proyecto: Editor de Texto con Pilas (Undo/Redo)

## 🎯 Objetivo del proyecto

Implementar un **editor de texto simple** con funcionalidades de **deshacer (undo)** y **rehacer (redo)** utilizando **dos pilas** (`pilaEjecucion`).
Practica estructuras de datos, patrones de diseño y manejo de estado.

---

## 🧠 Arquitectura del proyecto

EditorPila.java ← Controlador del menú y lógica de negocio
↓
pilaEjecucion.java ← Estructura de datos Stack personalizada

text

- **pilaUndo**: Almacena las líneas escritas (historial para deshacer).
- **pilaRedo**: Almacena acciones deshechas (historial para rehacer).
- **pilaEjecucion**: Clase reusable que implementa una pila con ArrayList.

---

## 📂 Archivos del proyecto

| Archivo              | Descripción |
|----------------------|-------------|
| `pilaEjecucion.java` | Implementación de la estructura Pila (Stack). |
| `EditorPila.java`    | Editor principal con menú interactivo y operaciones undo/redo. |

---

## ▶️ Instrucciones de ejecución

1. Asegúrate de tener **Java 8 o superior** instalado.
2. Coloca ambos archivos en la **misma carpeta**.
3. Compila los archivos:

   ```bash
   javac pilaEjecucion.java EditorPila.java
Ejecuta el programa:

bash
java EditorPila
Interactúa con el menú:

1: Escribir nueva línea
2: Deshacer última acción
3: Rehacer acción deshecha
4: Ver estado de las pilas
5: Salir

📸 Ejemplo de ejecución
text
=== EDITOR CON PILAS ===
1. Escribir línea
2. Deshacer
3. Rehacer
4. Mostrar pilas
5. Salir
Opción: 1
Línea: Hola mundo
✓ Agregada: Hola mundo

=== EDITOR CON PILAS ===
Opción: 1
Línea: Segunda línea
✓ Agregada: Segunda línea

=== EDITOR CON PILAS ===
Opción: 4
Undo: ["Segunda línea", "Hola mundo"] <- cima
Redo: []

=== EDITOR CON PILAS ===
Opción: 2
↶ Deshecho: Segunda línea


👥 Contribuyentes
Nombre completo	Rol / Descripción
Jorge González - Programador