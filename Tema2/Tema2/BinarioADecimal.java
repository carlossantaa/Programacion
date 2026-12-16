import java.util.Scanner;

public class BinarioADecimal {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce un número binario de máximo 8 cifras: ");
        String binario = teclado.nextLine();

        // Comprobar que tiene como máximo 8 cifras
        if (binario.length() > 8) {
            System.out.println("El número no puede tener más de 8 cifras.");
        } else {
            // Comprobar que solo contiene 0 y 1
            boolean correcto = true;

            for (int i = 0; i < binario.length(); i++) {
                if (binario.charAt(i) != '0' && binario.charAt(i) != '1') {
                    correcto = false;
                }
            }

            if (correcto) {
                int decimal = Integer.parseInt(binario, 2);

                System.out.println("El valor decimal es: " + decimal);
            } else {
                System.out.println("El número solo puede contener ceros y unos.");
            }
        }

        teclado.close();
    }
}