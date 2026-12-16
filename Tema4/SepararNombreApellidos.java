
import java.util.Scanner;

public class SepararNombreApellidos {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String nombreCompleto;
        String nombre;
        String primerApellido;
        String segundoApellido;

        System.out.print("Introduce tu nombre y dos apellidos: ");
        nombreCompleto = teclado.nextLine();

        String[] partes = nombreCompleto.split(" ");

        if (partes.length == 3) {
            nombre = partes[0];
            primerApellido = partes[1];
            segundoApellido = partes[2];

            System.out.println("Nombre: " + nombre);
            System.out.println("Primer apellido: " + primerApellido);
            System.out.println("Segundo apellido: " + segundoApellido);
        } else {
            System.out.println("Debes introducir un nombre y dos apellidos.");
        }

        teclado.close();
    }
}

