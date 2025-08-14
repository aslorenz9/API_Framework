package util;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FileLogger {

    // 🔹 Guardar resultados específicos (XML claro + respuesta descifrada)
    public static void guardarResultado(String xmlClaro, String respuestaDescifrada) {
        try {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String nombreArchivo = "target/respuesta_" + timestamp + ".txt";

            BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo));
            writer.write("📝 XML ENVIADO (CLARO):\n");
            writer.write(xmlClaro);
            writer.write("\n\n🔓 RESPUESTA DESCIFRADA:\n");
            writer.write(respuestaDescifrada);
            writer.close();

            System.out.println("📄 Resultado guardado en: " + nombreArchivo);
        } catch (IOException e) {
            System.err.println("❌ Error al escribir archivo: " + e.getMessage());
        }
    }

    // 🔹 Log de información general
    public static void logInfo(String mensaje) {
        log("INFO", mensaje);
    }

    // 🔹 Log de advertencia
    public static void logWarning(String mensaje) {
        log("WARNING", mensaje);
    }

    // 🔹 Log de error
    public static void logError(String mensaje) {
        log("ERROR", mensaje);
    }

    // 🔹 Método privado que centraliza la escritura en archivo
    private static void log(String tipo, String mensaje) {
        try {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String nombreArchivo = "target/log_" + tipo.toLowerCase() + ".txt";

            BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo, true)); // append
            writer.write("[" + timestamp + "] [" + tipo + "] " + mensaje + "\n");
            writer.close();

            System.out.println("[" + tipo + "] " + mensaje);
        } catch (IOException e) {
            System.err.println("❌ Error al escribir log: " + e.getMessage());
        }
    }
}
