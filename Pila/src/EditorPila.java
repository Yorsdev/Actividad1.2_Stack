import java.util.Scanner;

public class EditorPila {
    private PilaEjecucion pilaUndo;
    private PilaEjecucion pilaRedo;
    private Scanner sc = new Scanner(System.in);

    public EditorPila() {
        this.pilaUndo = new PilaEjecucion();
        this.pilaRedo = new PilaEjecucion();
        this.sc = new Scanner(System.in);
    }

    public static void main(String[] args) {
        new EditorPila().menu();
    }

    public void menu() {
        while (true) {
            System.out.println("\n=== EDITOR CON PILAS ===");
            System.out.println("1. Escribir línea");
            System.out.println("2. Deshacer");
            System.out.println("3. Rehacer");
            System.out.println("4. Mostrar pilas");
            System.out.println("5. Salir");
            System.out.print("Opción: ");

            int opcion = sc.nextInt(); sc.nextLine();

            switch (opcion) {
                case 1 -> escribir();
                case 2 -> deshacer();
                case 3 -> rehacer();
                case 4 -> mostrar();
                case 5 -> {
                    sc.close();
                    return;
                }
                default -> System.out.println("Opción inválida");
            }
        }
    }

    private void escribir() {
        System.out.print("Línea: ");
        String linea = sc.nextLine();
        pilaUndo.push(linea);
        pilaRedo.clear();
        System.out.println("✓ Agregada: " + linea);
    }

    private void deshacer() {
        String linea = pilaUndo.pop();
        if (linea != null) {
            pilaRedo.push(linea);
            System.out.println("↶ Deshecho: " + linea);
        } else {
            System.out.println("ℹ️ Nada que deshacer");
        }
    }

    private void rehacer() {
        String linea = pilaRedo.pop();
        if (linea != null) {
            pilaUndo.push(linea);
            System.out.println("↷ Rehizo: " + linea);
        } else {
            System.out.println("ℹ️ Nada que rehacer");
        }
    }

    private void mostrar() {
        System.out.println("Undo: " + pilaUndo);
        System.out.println("Redo: " + pilaRedo);
    }
}
