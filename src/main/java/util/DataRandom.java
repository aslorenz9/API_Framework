package util;

import java.security.SecureRandom;
import java.util.Random;

public class DataRandom {

    private static final Random random = new SecureRandom();
    private static final String[] nombres = {"Juan", "Ana", "Carlos", "Luisa", "Pedro", "Maria", "Jorge", "Diana"};
    private static final String[] apellidos = {"Gomez", "Rodriguez", "Lopez", "Fernandez", "Martinez"};

    // Referencia aleatoria de n caracteres
    public static String randReferencia(int longitud) {
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < longitud; i++) {
            sb.append(caracteres.charAt(random.nextInt(caracteres.length())));
        }
        return sb.toString();
    }

    // Nombre aleatorio
    public static String getRandomName() {
        String nombre = nombres[random.nextInt(nombres.length)];
        String apellido = apellidos[random.nextInt(apellidos.length)];
        return nombre + " " + apellido;
    }

    // Número de tarjeta aleatorio según tipo (solo Visa/MasterCard)
    public static String getRandomCardNumber(String tipo) {
        String prefix = tipo.equalsIgnoreCase("VISA") ? "4" : "5";
        StringBuilder card = new StringBuilder(prefix);
        for (int i = 0; i < 15; i++) {
            card.append(random.nextInt(10));
        }
        return card.toString();
    }

    // CVV aleatorio según tipo (3 o 4 dígitos)
    public static String randNumeroCvv(String tipo) {
        int longitud = tipo.equalsIgnoreCase("AMEX") ? 4 : 3;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < longitud; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    // Mes y año de expiración aleatorios (rango definido)
    public static String randNumeroFexp(int min, int max) {
        int valor = random.nextInt((max - min + 1)) + min;
        return String.format("%02d", valor);
    }

    // Monto aleatorio entre min y max
    public static String randMonto(int min, int max) {
        double monto = min + (max - min) * random.nextDouble();
        return String.format("%.2f", monto);
    }

    // Número de habitación aleatorio (alfanumérico)
    public static String generarNumeroDepto(int longitud) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < longitud; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }
}
