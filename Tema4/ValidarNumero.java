
import java.util.Scanner;

public class ValidarNumero {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String numero;

        System.out.print("Introduce un numero de entre 2 y 7 digitos: ");
        numero = teclado.nextLine();

        if (numero.length() >= 2 && numero.length() <= 7 && numero.matches("[0-9]+")) {
            System.out.println("El numero es correcto.");
        } 
        else {
            System.out.println("El numero no es correcto.");
        }

        teclado.close();
    }
}

