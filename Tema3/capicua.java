import java.util.Scanner;

public class capicua {
    public static void main(String[] args) {
        // Creamos el Scanner para leer por teclado
        Scanner teclado = new Scanner(System.in);

        // Declaramos las variables
        int numero;
        int original;
        int invertido = 0;
        int resto;

        // Pedimos el numero al usuario
        System.out.print("Introduce un numero entero positivo de hasta 5 cifras: ");
        numero = teclado.nextInt();

        // Guardamos el numero original
        original = numero;

        // Invertimos el numero cifra a cifra
        while (numero > 0) {
            resto = numero % 10; // Obtenemos la ultima cifra
            invertido = invertido * 10 + resto; // Construimos el numero invertido
            numero = numero / 10; // Eliminamos la ultima cifra
        }

        // Comprobamos si el numero es capicua
        if (original == invertido) {
            System.out.println("El numero es capicua.");
        } else {
            System.out.println("El numero no es capicua.");
        }

        // Cerramos el Scanner
        teclado.close();
    }
}
