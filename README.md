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

<img width="1920" height="1080" alt="Captura desde 2026-03-09 22-26-09" src="https://github.com/user-attachments/assets/6cb30487-a7b8-4e06-8331-7f63f9f42ca6" />
<img width="1920" height="1080" alt="Captura desde 2026-03-09 22-26-12" src="https://github.com/user-attachments/assets/3b11bdae-fb4e-4a86-a4a2-7579480c5948" />
<img width="1920" height="1080" alt="Captura desde 2026-03-09 22-26-16" src="https://github.com/user-attachments/assets/922a66aa-8389-4271-8657-f17710b90a84" />
<img width="1920" height="1080" alt="Captura desde 2026-03-09 22-26-38" src="https://github.com/user-attachments/assets/20f16c81-4d00-4d92-96e6-a932e0cc1d83" />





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
