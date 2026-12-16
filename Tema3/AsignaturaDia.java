import java.util.Scanner;

public class AsignaturaDia {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce un día de la semana: ");
        String dia = teclado.nextLine().toLowerCase();

        switch (dia) {
            case "lunes":
                System.out.println("A primera hora tienes Lenguaje de marca.");
                break;

            case "martes":
                System.out.println("A primera hora tienes Bases de Datos.");
                break;

            case "miércoles":
            case "miercoles":
                System.out.println("A primera hora tienes Sistemas informáticos.");
                break;

            case "jueves":
                System.out.println("A primera hora tienes Programación.");
                break;

            case "viernes":
                System.out.println("A primera hora tienes Entorno de desarrolloL.");
                break;

            default:
                System.out.println("El día introducido no es válido.");
        }

        teclado.close();
    }
}
