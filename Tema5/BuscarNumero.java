
import java.util.Scanner;

public class BuscarNumero {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int numero;
        boolean encontrado = false;

        System.out.print("Introduce un número (27 para terminar): ");
        numero = teclado.nextInt();

        while (numero != 27) {

            if (numero == 14) {
                encontrado = true;
            }

            System.out.print("Introduce otro número (27 para terminar): ");
            numero = teclado.nextInt();
        }

        if (encontrado) {
            System.out.println("Sí se ha introducido el número 14.");
        } else {
            System.out.println("No se ha introducido el número 14.");
        }

        teclado.close();
    }
}

