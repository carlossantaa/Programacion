import java.util.Scanner;

public class DividePalabras {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduzca una palabra: ");
        String palabra = teclado.nextLine();

        int posicion = palabra.indexOf('A');

        if (posicion != -1) {
            String parte1 = palabra.substring(0, posicion);
            String parte2 = palabra.substring(posicion);

            System.out.println("Primera parte: " + parte1);
            System.out.println("Segunda parte: " + parte2);
        } else {
            System.out.println("La palabra no contiene la letra A.");
        }

        teclado.close();
    }
}