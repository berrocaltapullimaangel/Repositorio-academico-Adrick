import java.util.Scanner;

public class PromedioNotas {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double[] notas = new double[3];
        int registradas = 0;

        while (registradas < notas.length) {
            System.out.printf("Nota %d: ", registradas + 1);
            try {
                double nota = Double.parseDouble(entrada.nextLine().trim());
                if (!(nota >= 0 && nota <= 20)) {
                    System.out.println("La nota debe estar entre 0 y 20.");
                    continue;
                }
                notas[registradas] = nota;
                registradas++;
            } catch (NumberFormatException error) {
                System.out.println("Ingresa un número válido.");
            }
        }

        double suma = 0;
        for (double nota : notas) {
            suma += nota;
        }
        double promedio = suma / notas.length;
        System.out.printf("Promedio: %.2f%n", promedio);
        System.out.println(promedio >= 11 ? "Aprobado." : "Desaprobado.");
    }
}
