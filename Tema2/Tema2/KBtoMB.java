import java.util.Scanner;

public class KBtoMB {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce los KB: ");
        double kb = teclado.nextDouble();

        double mb = kb / 1024;

        System.out.println(kb + " KB son " + mb + " MB");

        teclado.close();
    }
}