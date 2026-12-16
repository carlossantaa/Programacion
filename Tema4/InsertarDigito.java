
import java.util.Scanner;

public class InsertarDigito {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        long numero;
        int posicion;
        int digito;

        System.out.print("Por favor, introduzca un numero entero positivo: ");
        numero = teclado.nextLong();

        System.out.print("Introduzca la posicion donde quiere insertar: ");
        posicion = teclado.nextInt();

        System.out.print("Introduzca el digito que quiere insertar: ");
        digito = teclado.nextInt();

        String numeroTexto = String.valueOf(numero);

        String parteIzquierda = numeroTexto.substring(0, posicion - 1);
        String parteDerecha = numeroTexto.substring(posicion - 1);

        String resultado = parteIzquierda + digito + parteDerecha;

        System.out.println("El numero resultante es: " + resultado);

        teclado.close();
    }
}

