import java.util.Scanner;

public class MBtoKB {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce los MB: ");
        double mb = teclado.nextDouble();

        double kb = mb * 1024;

        System.out.println(mb + " MB son " + kb + " KB");

        teclado.close();
    }
}