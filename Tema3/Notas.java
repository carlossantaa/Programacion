import java.util.Scanner;

public class Notas {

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

        // Inicializar el maximo y el minimo
        maximo = notas[0];
        minimo = notas[0];

        // Mostrar los resultados de cada nota
        for (int i = 0; i < 5; i++) {

            double nota = notas[i];

            double alza = Math.ceil(nota * 10) / 10.0;
            double baja = Math.floor(nota * 10) / 10.0;
            int truncada = (int) nota;

            System.out.println("Nota original: " + nota);
            System.out.printf("Redondeada al alza: %.1f%n", alza);
            System.out.printf("Redondeada a la baja: %.1f%n", baja);
            System.out.println("Nota truncada: " + truncada);

            suma = suma + nota;

            if (nota > maximo) {
                maximo = nota;
            }

            if (nota < minimo) {
                minimo = nota;
            }

            System.out.println();
        }

        // Calcular y mostrar la media
        double media = suma / 5;

        System.out.printf("La media es: %.2f%n", media);
        System.out.println("La nota maxima es: " + maximo);
        System.out.println("La nota minima es: " + minimo);

        teclado.close();
    }
}
