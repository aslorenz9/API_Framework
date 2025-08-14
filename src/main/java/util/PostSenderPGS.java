package util;

import java.io.*;
import java.net.*;

public class PostSenderPGS {

    /**
     * Envía un XML cifrado al servicio mediante POST.
     *
     * @param url        URL del servicio
     * @param data0      Identificador adicional
     * @param xmlCifrado XML cifrado a enviar
     * @return Respuesta del servicio como String
     * @throws Exception en caso de fallo en la comunicación
     */
    public static String postRequest(String url, String data0, String xmlCifrado) throws Exception {
        StringBuilder respuesta = new StringBuilder();

        try {
            String param = "xml";
            String cadena = "<pgs><data0>" + data0 + "</data0><data>" + xmlCifrado + "</data></pgs>";

            URL urlObj = new URL(url);
            String data = URLEncoder.encode(param, "UTF-8") + "=" + URLEncoder.encode(cadena, "UTF-8");

            URLConnection conn = urlObj.openConnection();
            conn.setDoOutput(true);

            // Uso try-with-resources para asegurar cierre de streams
            try (OutputStreamWriter wr = new OutputStreamWriter(conn.getOutputStream())) {
                wr.write(data);
                wr.flush();
            }

            try (BufferedReader rd = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
                String linea;
                while ((linea = rd.readLine()) != null) {
                    respuesta.append(linea);
                }
            }

            System.out.println("\n📤 XML Enviado:\n" + cadena);
            System.out.println("\n✅ Respuesta del servicio:\n" + respuesta.toString());

            return respuesta.toString();

        } catch (Exception e) {
            throw new Exception("❌ Error al enviar POST: " + e.getMessage(), e);
        }
    }
}
