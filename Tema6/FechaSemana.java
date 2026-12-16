
import java.util.Scanner;

public class FechaSemana {

    static Scanner teclado = new Scanner(System.in);

    // 1. Lee un dia valido (entre 1 y 31)
    public static int LeeDiaValido() {
        int dia;

        do {
            System.out.print("Introduce el dia: ");
            dia = teclado.nextInt();

            if (dia < 1 || dia > 31) {
                System.out.println("Dia no valido.");
            }

        } while (dia < 1 || dia > 31);

        return dia;
    }

    // 2. Lee un mes valido (entre 1 y 12)
    public static int LeeMesValido() {
        int mes;

        do {
            System.out.print("Introduce el mes: ");
            mes = teclado.nextInt();

            if (mes < 1 || mes > 12) {
                System.out.println("Mes no valido.");
            }

        } while (mes < 1 || mes > 12);

        return mes;
    }

    // 3. Lee un año valido
    public static int LeeAnioValido() {
        int anio;

        do {
            System.out.print("Introduce el año: ");
            anio = teclado.nextInt();

            if (anio < 1) {
                System.out.println("Año no valido.");
            }

        } while (anio < 1);

        return anio;
    }

    // Funcion auxiliar: comprueba si un año es bisiesto
    public static boolean esBisiesto(int anio) {
        return (anio % 4 == 0 && anio % 100 != 0)
                || (anio % 400 == 0);
    }

    // Funcion auxiliar: devuelve los dias de un mes
    public static int diasMes(int mes, int anio) {

        switch (mes) {

            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                return 31;

            case 4:
            case 6:
            case 9:
            case 11:
                return 30;

            case 2:
                if (esBisiesto(anio)) {
                    return 29;
                } else {
                    return 28;
                }

            default:
                return 0;
        }
    }

    // 4. Calcula el dia de la semana
    public static int DiaSemana(int dia, int mes, int anio) {

        int a, b, c, n;

        if (mes == 1 || mes == 2) {
            a = mes + 10;
            b = (anio - 1) % 100;
            c = (anio - 1) / 100;
        } else {
            a = mes - 2;
            b = anio % 100;
            c = anio / 100;
        }

        n = (700 + (26 * a - 2) / 10 + dia + b + b / 4
                + c / 4 - 2 * c) % 7;

        // El enunciado indica que domingo = 0.
        // Convertimos el resultado a valores del 1 al 7.
        if (n == 0) {
            return 7;
        } else {
            return n;
        }
    }

    // 5. Devuelve el nombre del dia
    public static String DiaEnLetra(int nDia) {

        switch (nDia) {

            case 1:
                return "Lunes";

            case 2:
                return "Martes";

            case 3:
                return "Miercoles";

            case 4:
                return "Jueves";

            case 5:
                return "Viernes";

            case 6:
                return "Sabado";

            case 7:
                return "Domingo";

            default:
                return "Dia incorrecto";
        }
    }

    // PROGRAMA PRINCIPAL
    public static void main(String[] args) {

        int dia, mes, anio;
        int numeroDia;

        System.out.println("===== CALCULAR DIA DE LA SEMANA =====");

        dia = LeeDiaValido();
        mes = LeeMesValido();
        anio = LeeAnioValido();

        // Comprobar que el dia existe en ese mes
        while (dia > diasMes(mes, anio)) {

            System.out.println("La fecha no es valida.");

            dia = LeeDiaValido();
        }

        // Calcular el dia de la semana
        numeroDia = DiaSemana(dia, mes, anio);

        System.out.println();
        System.out.println("Fecha introducida: "
                + dia + "/" + mes + "/" + anio);

        System.out.println("El dia de la semana es: "
                + DiaEnLetra(numeroDia));

        teclado.close();
    }
}

