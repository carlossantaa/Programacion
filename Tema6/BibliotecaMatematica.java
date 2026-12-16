
import java.util.Scanner;

public class BibliotecaMatematica {

    // 1. Comprueba si un numero es capicua
    public static boolean esCapicua(int numero) {
        return numero == voltea(numero);
    }

    // 2. Calcula una potencia
    public static long potencia(int base, int exponente) {
        long resultado = 1;

        for (int i = 1; i <= exponente; i++) {
            resultado = resultado * base;
        }

        return resultado;
    }

    // 3. Cuenta los digitos de un numero
    public static int digitos(int numero) {
        numero = Math.abs(numero);

        if (numero == 0) {
            return 1;
        }

        int contador = 0;

        while (numero > 0) {
            numero = numero / 10;
            contador++;
        }

        return contador;
    }

    // 4. Da la vuelta a un numero
    public static int voltea(int numero) {
        int invertido = 0;

        while (numero > 0) {
            int digito = numero % 10;
            invertido = invertido * 10 + digito;
            numero = numero / 10;
        }

        return invertido;
    }

    // 5. Quita n digitos por detras
    public static int quitaPorDetras(int numero, int n) {
        for (int i = 0; i < n; i++) {
            numero = numero / 10;
        }

        return numero;
    }

    // 6. Pega un digito por delante
    public static int pegaPorDelante(int numero, int digito) {
        return digito * (int) potencia(10, digitos(numero)) + numero;
    }

    // MENU PRINCIPAL
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int opcion;

        do {
            System.out.println("\n===== BIBLIOTECA MATEMATICA =====");
            System.out.println("1. Comprobar si un numero es capicua");
            System.out.println("2. Calcular una potencia");
            System.out.println("3. Contar los digitos de un numero");
            System.out.println("4. Dar la vuelta a un numero");
            System.out.println("5. Quitar digitos por detras");
            System.out.println("6. Pegar un digito por delante");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");

            opcion = teclado.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Introduce un numero: ");
                    int num1 = teclado.nextInt();

                    if (esCapicua(num1)) {
                        System.out.println("El numero es capicua.");
                    } else {
                        System.out.println("El numero no es capicua.");
                    }
                    break;

                case 2:
                    System.out.print("Introduce la base: ");
                    int base = teclado.nextInt();

                    System.out.print("Introduce el exponente: ");
                    int exponente = teclado.nextInt();

                    System.out.println("Resultado: " +
                            potencia(base, exponente));
                    break;

                case 3:
                    System.out.print("Introduce un numero: ");
                    int num2 = teclado.nextInt();

                    System.out.println("Tiene " + digitos(num2) + " digitos.");
                    break;

                case 4:
                    System.out.print("Introduce un numero: ");
                    int num3 = teclado.nextInt();

                    System.out.println("Numero invertido: " + voltea(num3));
                    break;

                case 5:
                    System.out.print("Introduce un numero: ");
                    int num4 = teclado.nextInt();

                    System.out.print("Cuantos digitos quieres quitar: ");
                    int n = teclado.nextInt();

                    System.out.println("Resultado: " +
                            quitaPorDetras(num4, n));
                    break;

                case 6:
                    System.out.print("Introduce un numero: ");
                    int num5 = teclado.nextInt();

                    System.out.print("Introduce el digito que quieres pegar: ");
                    int digito = teclado.nextInt();

                    System.out.println("Resultado: " +
                            pegaPorDelante(num5, digito));
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);

        teclado.close();
    }
}

