import java.util.Scanner;

public class Conversor {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("1. Kilómetros a millas");
        System.out.println("2. Millas a kilómetros");
        String opcion = entrada.nextLine().trim();

        if (!opcion.equals("1") && !opcion.equals("2")) {
            System.out.println("Opción inválida.");
            return;
        }

        System.out.print("Distancia: ");
        try {
            double distancia = Double.parseDouble(entrada.nextLine().trim());
            if (!Double.isFinite(distancia) || distancia < 0) {
                System.out.println("Ingresa una distancia válida y no negativa.");
                return;
            }

            double kilometrosPorMilla = 1.609344;
            if (opcion.equals("1")) {
                System.out.printf("%.2f millas%n", distancia / kilometrosPorMilla);
            } else {
                System.out.printf("%.2f km%n", distancia * kilometrosPorMilla);
            }
        } catch (NumberFormatException error) {
            System.out.println("Ingresa un número válido.");
        }
    }
}
