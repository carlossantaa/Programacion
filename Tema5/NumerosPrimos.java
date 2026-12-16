
import java.util.Scanner;

public class NumerosPrimos {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int M, N;
        boolean primo;

        System.out.print("Introduce el primer número (M): ");
        M = teclado.nextInt();

        System.out.print("Introduce el segundo número (N): ");
        N = teclado.nextInt();

        System.out.println("Los números primos entre " + M + " y " + N + " son:");

        for (int i = M; i <= N; i++) {

            primo = true;

            if (i < 2) {
                primo = false;
            }

            for (int j = 2; j < i; j++) {

                if (i % j == 0) {
                    primo = false;
                }
            }

            if (primo) {
                System.out.println(i);
            }
        }

        teclado.close();
    }
}
