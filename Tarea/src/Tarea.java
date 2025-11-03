import java.io.*;
import java.util.*;

// Clase que representa una tarea
class Tarea {
    private String descripcion;
    private boolean completada;

    public Tarea(String descripcion) {
        this.descripcion = descripcion;
        this.completada = false;
    }

    public Tarea(String descripcion, boolean completada) {
        this.descripcion = descripcion;
        this.completada = completada;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public boolean estaCompletada() {
        return completada;
    }

    public void marcarCompletada() {
        completada = true;
    }

    @Override
    public String toString() {
        return (completada ? "[✔]" : "[ ]") + " " + descripcion;
    }

    // Convierte la tarea a un formato para guardar en archivo
    public String toFileString() {
        return descripcion + ";" + completada;
    }

    // Crea una tarea a partir de una línea del archivo
    public static Tarea fromFileString(String linea) {
        String[] partes = linea.split(";");
        if (partes.length == 2) {
            String desc = partes[0];
            boolean comp = Boolean.parseBoolean(partes[1]);
            return new Tarea(desc, comp);
        } else {
            return new Tarea(linea); // Fallback
        }
    }
}

class TaskManager {
    private static final String ARCHIVO_TAREAS = "tasks.txt";
    private static ArrayList<Tarea> tareas = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        cargarTareas();

        while (true) {
            System.out.println("\n=== GESTOR DE TAREAS ===");
            System.out.println("1. Listar tareas");
            System.out.println("2. Añadir tarea");
            System.out.println("3. Marcar tarea como completada");
            System.out.println("4. Eliminar tarea");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");

            String opcion = sc.nextLine();

            switch (opcion) {
                case "1":
                    listarTareas();
                    break;
                case "2":
                    añadirTarea();
                    break;
                case "3":
                    completarTarea();
                    break;
                case "4":
                    eliminarTarea();
                    break;
                case "5":
                    guardarTareas();
                    System.out.println("¡Hasta luego!");
                    return;
                default:
                    System.out.println("Opción no válida, intenta de nuevo.");
            }
        }
    }

    // --- Funciones del gestor ---
    private static void listarTareas() {
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas registradas.");
            return;
        }

        System.out.println("\n--- TAREAS ---");
        for (int i = 0; i < tareas.size(); i++) {
            System.out.println((i + 1) + ". " + tareas.get(i));
        }
    }

    private static void añadirTarea() {
        System.out.print("Descripción de la tarea: ");
        String desc = sc.nextLine();
        tareas.add(new Tarea(desc));
        System.out.println("Tarea añadida correctamente.");
    }

    private static void completarTarea() {
        listarTareas();
        if (tareas.isEmpty()) return;

        try {
            System.out.print("Número de la tarea a marcar como completada: ");
            int num = Integer.parseInt(sc.nextLine());
            if (num < 1 || num > tareas.size()) {
                System.out.println("Número inválido.");
            } else {
                tareas.get(num - 1).marcarCompletada();
                System.out.println("Tarea marcada como completada.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Introduce un número válido.");
        }
    }

    private static void eliminarTarea() {
        listarTareas();
        if (tareas.isEmpty()) return;

        try {
            System.out.print("Número de la tarea a eliminar: ");
            int num = Integer.parseInt(sc.nextLine());
            if (num < 1 || num > tareas.size()) {
                System.out.println("Número inválido.");
            } else {
                Tarea eliminada = tareas.remove(num - 1);
                System.out.println("Tarea eliminada: " + eliminada.getDescripcion());
            }
        } catch (NumberFormatException e) {
            System.out.println("Introduce un número válido.");
        }
    }

    // --- Funciones de persistencia ---
    private static void cargarTareas() {
        File archivo = new File(ARCHIVO_TAREAS);
        if (!archivo.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                tareas.add(Tarea.fromFileString(linea));
            }
        } catch (IOException e) {
            System.out.println("Error al cargar las tareas: " + e.getMessage());
        }
    }

    private static void guardarTareas() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO_TAREAS))) {
            for (Tarea t : tareas) {
                pw.println(t.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Error al guardar las tareas: " + e.getMessage());
        }
    }
}

