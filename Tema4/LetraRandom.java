import java.util.Random;

public class LetraRandom {
    public static void main(String[] args) {
        Random aleatorio = new Random();
        String palabra = "";

        // Generar 5 letras mayúsculas aleatorias
        for (int i = 0; i < 5; i++) {
            char letra = (char) ('A' + aleatorio.nextInt(26));
            palabra += letra;
        }

        // Mostrar la palabra en mayúsculas
        System.out.println("Mayúsculas: " + palabra);

        // Mostrar las mismas letras en minúsculas
        System.out.println("Minúsculas: " + palabra.toLowerCase());
    }
}