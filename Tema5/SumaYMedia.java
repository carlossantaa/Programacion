
import java.util.Scanner;

public class SumaYMedia {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double numero;
        double suma = 0;
        double media;
        int contador = 0;

        System.out.print("Introduce un numero positivo (0 para terminar): ");
        numero = teclado.nextDouble();

        while (numero != 0) {

            suma = suma + numero;
            contador++;

            System.out.print("Introduce otro numero (0 para terminar): ");
            numero = teclado.nextDouble();
        }

        if (contador > 0) {
            media = suma / contador;

            System.out.println("La suma es: " + suma);
            System.out.println("La media es: " + media);
        } else {
            System.out.println("No se han introducido numeros.");
        }

        teclado.close();
    }
}

