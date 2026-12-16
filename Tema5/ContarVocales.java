
import java.util.Scanner;

public class ContarVocales {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String cadena;
        int contador = 0;

        System.out.print("Introduce una cadena de caracteres: ");
        cadena = teclado.nextLine();

        for (int i = 0; i < cadena.length(); i++) {

            char caracter = Character.toLowerCase(cadena.charAt(i));

            if (caracter == 'a' || caracter == 'e' ||
                caracter == 'i' || caracter == 'o' ||
                caracter == 'u') {

                contador++;
            }
        }

        System.out.println("El número de vocales es: " + contador);

        teclado.close();
    }
}
