import java.util.Scanner;

public class VolumenCono {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce el radio del cono: ");
        double radio = teclado.nextDouble();

        System.out.print("Introduce la altura del cono: ");
        double altura = teclado.nextDouble();

        double volumen = (1.0 / 3.0) * Math.PI * radio * radio * altura;

        System.out.println("El volumen del cono es: " + volumen);

        teclado.close();
    }
}