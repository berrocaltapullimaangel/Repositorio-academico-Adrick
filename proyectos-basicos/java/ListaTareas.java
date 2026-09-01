import java.util.ArrayList;
import java.util.Scanner;

public class ListaTareas {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        ArrayList<String> tareas = new ArrayList<>();

        while (true) {
            System.out.println("1. Agregar | 2. Listar | 3. Completar | 4. Salir");
            System.out.print("Opción: ");
            switch (entrada.nextLine().trim()) {
                case "1":
                    System.out.print("Tarea: ");
                    String tarea = entrada.nextLine().trim();
                    if (tarea.isEmpty()) {
                        System.out.println("Escribe una tarea.");
                    } else {
                        tareas.add(tarea);
                    }
                    break;
                case "2":
                    if (tareas.isEmpty()) {
                        System.out.println("No hay tareas pendientes.");
                    }
                    for (int indice = 0; indice < tareas.size(); indice++) {
                        System.out.printf("%d. %s%n", indice + 1, tareas.get(indice));
                    }
                    break;
                case "3":
                    completar(tareas, entrada);
                    break;
                case "4":
                    return;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    private static void completar(ArrayList<String> tareas, Scanner entrada) {
        System.out.print("Número de tarea: ");
        try {
            int numero = Integer.parseInt(entrada.nextLine().trim());
            if (numero < 1 || numero > tareas.size()) {
                System.out.println("Esa tarea no existe.");
                return;
            }
            System.out.println("Completada: " + tareas.remove(numero - 1));
        } catch (NumberFormatException error) {
            System.out.println("Ingresa un número entero.");
        }
    }
}
