import java.util.Scanner;

public class HoraDia {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce la hora (HH:MM): ");
        String horaCompleta = teclado.nextLine();

        String[] partes = horaCompleta.split(":");

        int hora = Integer.parseInt(partes[0]);
        int minutos = Integer.parseInt(partes[1]);

        if (hora >= 6 && hora <= 12) {
            System.out.println("Buenos días");
        } else if (hora >= 13 && hora <= 20) {
            System.out.println("Buenas tardes");
        } else if (hora >= 21 || hora <= 5) {
            System.out.println("Buenas noches");
        } else {
            System.out.println("Hora no válida");
        }

        teclado.close();
    }
}