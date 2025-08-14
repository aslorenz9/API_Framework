package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigManager {

    private static final Properties properties = new Properties();

    static {
        try {
            // 🔹 Ruta del properties dentro de src/main/resources
            FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
            properties.load(fis);
            fis.close();
        } catch (IOException e) {
            throw new RuntimeException("❌ No se pudo leer config.properties", e);
        }
    }

    private ConfigManager() {}

    /**
     * 🔹 Obtiene cualquier propiedad general
     */
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    /**
     * 🔹 Obtiene propiedad tipo entero
     */
    public static int getInt(String key) {
        String value = properties.getProperty(key);
        return value != null ? Integer.parseInt(value) : 0;
    }

    /**
     * 🔹 Obtiene la URL de la aplicación según el nombre pasado y el entorno configurado en 'env'.
     * Por ejemplo: para appName="Google" y env=UAT buscará "google_UAT_application".
     */
    public static String getApplicationUrl(String appName) {
        if (appName == null || appName.isEmpty()) {
            throw new RuntimeException("❌ El nombre de la aplicación no puede ser nulo o vacío");
        }

        String env = properties.getProperty("env", "DEV"); // Por defecto DEV si no existe env
        String key = appName.toLowerCase() + "_" + env + "_application";
        String url = properties.getProperty(key);

        if (url == null || url.isEmpty()) {
            throw new RuntimeException("❌ No se encontró la URL para la aplicación: "
                    + appName + " en el entorno: " + env);
        }

        return url;
    }
}
