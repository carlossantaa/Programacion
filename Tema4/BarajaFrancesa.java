import java.util.Random;

public class BarajaFrancesa {
    public static void main(String[] args) {

        String[] palos = {
            "picas", "corazones", "diamantes", "tréboles"
        };

        String[] cartas = {
            "A", "2", "3", "4", "5", "6", "7",
            "8", "9", "10", "J", "Q", "K"
        };

        Random aleatorio = new Random();

        int numeroCarta = aleatorio.nextInt(13);
        int numeroPalo = aleatorio.nextInt(4);

        System.out.println("La carta elegida al azar es: "
                + cartas[numeroCarta] + " de "
                + palos[numeroPalo]);
    }
}