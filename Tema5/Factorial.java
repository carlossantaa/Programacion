
import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int N;
        long factorial = 1;

        System.out.print("Introduce un número entero positivo: ");
        N = teclado.nextInt();

        for (int i = 1; i <= N; i++) {
            factorial = factorial * i;
        }

        System.out.println("El factorial de " + N + " es: " + factorial);

        teclado.close();
    }
}

