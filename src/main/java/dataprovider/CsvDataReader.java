package dataprovider;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class CsvDataReader {

    public static List<String[]> leerDatos(String nombreArchivoEnClasspath) {
        List<String[]> datos = new ArrayList<>();

        try (
                InputStream inputStream = CsvDataReader.class.getClassLoader().getResourceAsStream(nombreArchivoEnClasspath);
                BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))
        ) {
            String linea;
            boolean esEncabezado = true;

            while ((linea = reader.readLine()) != null) {
                if (esEncabezado) {
                    esEncabezado = false;
                    continue;
                }
                String[] valores = linea.split(",", -1);
                datos.add(valores);
            }

        } catch (Exception e) {
            throw new RuntimeException("❌ Error leyendo el archivo desde el classpath: " + e.getMessage(), e);
        }

        return datos;
    }
}
