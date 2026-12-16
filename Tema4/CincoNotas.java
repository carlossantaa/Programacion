import java.util.Scanner;

public class CincoNotas {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double[] notas = new double[5];
        double suma = 0;
        double maximo;
        double minimo;

        // Introducir las 5 notas
        for (int i = 0; i < 5; i++) {
            System.out.print("Introduce la nota " + (i + 1) + ": ");
            notas[i] = teclado.nextDouble();
        }

        maximo = notas[0];
        minimo = notas[0];

        // Mostrar los redondeos y calcular datos
        System.out.println("\nResultados:");

        for (int i = 0; i < 5; i++) {
            double alza = Math.ceil(notas[i] * 10) / 10;
            double baja = Math.floor(notas[i] * 10) / 10;
            int truncada = (int) notas[i];

            System.out.println("Nota original: " + notas[i]);
            System.out.println("Redondeada al alza: " + alza);
            System.out.println("Redondeada a la baja: " + baja);
            System.out.println("Truncada a las unidades: " + truncada);
            System.out.println();

            suma += notas[i];

            if (notas[i] > maximo) {
                maximo = notas[i];
            }

            if (notas[i] < minimo) {
                minimo = notas[i];
            }
        }

        double media = suma / 5;

        System.out.printf("Media: %.2f%n", media);
        System.out.println("Nota máxima: " + maximo);
        System.out.println("Nota mínima: " + minimo);

        teclado.close();
    }
}