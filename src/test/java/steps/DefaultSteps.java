package steps;

import dataprovider.CsvDataReader;
import io.restassured.response.Response;
import util.AESEncryption;
import util.FileLogger;
import util.ParameterHandler;
import util.PostSenderPGS;
import static org.junit.Assert.assertEquals;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import java.util.List;

public class DefaultSteps {

    private Response response;

    // Variables para persistencia entre pasos
    private String data0;
    private String xmlClaro;
    private String xmlCifrado;
    private String respuesta;
    private String respuestaEnClaro;
    private String urlServicio;
    private String keyAES;
    // Variables de negocio
    private String id_company;
    private String sucursal;
    private String usuario;
    private String pwd;
    private String reference;
    private String amount;
    private String moneda;
    private String fh_vigencia;
    private String mail_cliente;

    // -----------------------------
    // Step 1: Cargar datos del CSV
    // -----------------------------
    @Given("tengo los datos de entrada para generar el XML desde el archivo CSV {string}")
    public void cargarDatosDesdeCSV(String casoPrueba) throws Exception {
        try {
            List<String[]> registros = CsvDataReader.leerDatos("data/dt_retail_ventas.csv");

            String[] campos = registros.stream()
                    .filter(r -> r[0].trim().equalsIgnoreCase(casoPrueba))
                    .findFirst()
                    .orElseThrow(() -> new RuntimeException("No se encontró el caso de prueba: " + casoPrueba));

            // Asignación de variables
            data0 = campos[2].trim();
            urlServicio = campos[4].trim();
            id_company = campos[5].trim();
            sucursal = campos[6].trim();
            usuario = campos[7].trim();
            pwd = campos[8].trim();
            reference = campos[9].trim();
            amount = campos[10].trim();
            moneda = campos[11].trim();
            fh_vigencia = campos[15].trim();
            mail_cliente = campos[16].trim();

            // Clave AES sin espacios y validación
            keyAES = campos[1].trim().replaceAll("\\s+", "");
            System.out.println("🔑 Clave AES obtenida: '" + keyAES + "' | Longitud: " + keyAES.length());
            if (keyAES.length() != 16 && keyAES.length() != 32) {
                throw new RuntimeException(
                        "❌ Clave AES inválida. Debe tener 128 bits (16 bytes) o 256 bits (32 bytes). Longitud actual: " + keyAES.length()
                );
            }

            // Construcción XML claro
            xmlClaro = "<P>\n" +
                    "  <business>\n" +
                    "    <id_company>" + id_company + "</id_company>\n" +
                    "    <id_branch>" + sucursal + "</id_branch>\n" +
                    "    <user>" + usuario + "</user>\n" +
                    "    <pwd>" + pwd + "</pwd>\n" +
                    "  </business>\n" +
                    "  <url>\n" +
                    "    <reference>" + reference + "</reference>\n" +
                    "    <amount>" + amount + "</amount>\n" +
                    "    <moneda>" + moneda + "</moneda>\n" +
                    "    <canal>W</canal>\n" +
                    "    <fh_vigencia>" + fh_vigencia + "</fh_vigencia>\n" +
                    "    <mail_cliente>" + mail_cliente + "</mail_cliente>\n" +
                    "    <datos_adicionales>\n" +
                    "      <data display=\"false\" id=\"1\">\n" +
                    "        <label>PRINCIPAL</label>\n" +
                    "        <value>" + campos[19].trim() + "</value>\n" +
                    "      </data>\n" +
                    "    </datos_adicionales>\n" +
                    "  </url>\n" +
                    "</P>";

            System.out.println("📝 XML Claro:\n" + xmlClaro);
            FileLogger.logInfo("📝 XML Claro:\n" + xmlClaro);

        } catch (Exception e) {
            throw new RuntimeException("❌ Error cargando CSV o generando XML: " + e.getMessage(), e);
        }
    }


    // -----------------------------
    // Step 2: Cifrar XML
    // -----------------------------
    @When("genero el XML y lo cifro con AES")
    public void cifrarXML() {
        try {
            // Validación de clave antes de cifrar
            if (keyAES == null || (keyAES.length() != 16 && keyAES.length() != 32)) {
                throw new RuntimeException(
                        "❌ Clave AES inválida antes de cifrar. Longitud actual: " +
                                (keyAES == null ? "null" : keyAES.length())
                );
            }

            xmlCifrado = AESEncryption.encrypt(xmlClaro, keyAES);
            System.out.println("📦 XML Cifrado:\n" + xmlCifrado);
            FileLogger.logInfo("📦 XML Cifrado:\n" + xmlCifrado);

        } catch (Exception e) {
            throw new RuntimeException("❌ Error cifrando XML: " + e.getMessage(), e);
        }
    }

    // -----------------------------
    // Step 3: Enviar XML al servicio
    // -----------------------------
    @When("envío el XML cifrado al servicio")
    public void enviarXMLAlServicio() {
        try {
            respuesta = PostSenderPGS.postRequest(urlServicio, data0, xmlCifrado);
            System.out.println("📤 Respuesta cruda del servicio:\n" + respuesta);
            FileLogger.logInfo("📤 XML Enviado:\n" + xmlCifrado);
            FileLogger.logInfo("✅ Respuesta del servicio:\n" + respuesta);
        } catch (Exception e) {
            throw new RuntimeException("❌ Error al enviar XML al servicio: " + e.getMessage(), e);
        }
    }

    // -----------------------------
    // Step 4: Validar respuesta descifrada
    // -----------------------------
    @Then("la respuesta descifrada debe ser válida y mostrarse en consola")
    public void validarRespuesta() {
        try {
            respuestaEnClaro = AESEncryption.decrypt(respuesta, keyAES);
            System.out.println("🔓 Respuesta Descifrada:\n" + respuestaEnClaro);
            FileLogger.logInfo("🔓 Respuesta Descifrada:\n" + respuestaEnClaro);

            if (!respuestaEnClaro.contains("<status>200</status>")) {
                FileLogger.logError("❌ Respuesta no contiene status 200");
                throw new AssertionError("❌ Respuesta no contiene status 200");
            }

        } catch (Exception e) {
            throw new RuntimeException("❌ Error al validar o descifrar la respuesta: " + e.getMessage(), e);
        }
    }

    // -----------------------------
    // Step 5: Validar status code
    // -----------------------------
    @Then("el status code de la respuesta debe ser {int}")
    public void verificar_codigo_de_estado(int expectedStatus) {
        response = (Response) ParameterHandler.get("response");
        int actualStatus = response.getStatusCode();
        FileLogger.logInfo("🔍 Verificando código de estado. Esperado: " + expectedStatus + ", Actual: " + actualStatus);
        assertEquals(expectedStatus, actualStatus);
    }

    // -----------------------------
    // Step 6: Guardar XML y respuesta en log
    // -----------------------------
    @Then("se deben registrar en el log el XML enviado y la respuesta descifrada")
    public void guardar_respuesta() {
        FileLogger.guardarResultado(xmlClaro, respuestaEnClaro);
    }

    // -----------------------------
    // Step 7: Extraer valor de respuesta
    // -----------------------------
    @Then("extraigo {string} de la respuesta y guardo en {string}")
    public void extraer_valor_de_respuesta(String xmlPath, String variableName) {
        response = (Response) ParameterHandler.get("response");
        String value = response.xmlPath().getString(xmlPath);
        ParameterHandler.set(variableName, value);
        FileLogger.logInfo("📌 Valor extraído: " + value + " guardado en variable: " + variableName);
    }

    // Step: Mostrar respuesta descifrada en XML claro
// -----------------------------
    @Then("muestro la respuesta descifrada como XML")
    public void mostrarRespuestaDescifrada() {
        if (respuestaEnClaro != null && !respuestaEnClaro.isEmpty()) {
            System.out.println("📝 Respuesta Descifrada (XML Claro):\n" + respuestaEnClaro);
            FileLogger.logInfo("📝 Respuesta Descifrada (XML Claro):\n" + respuestaEnClaro);
        } else {
            System.out.println("⚠️ No hay respuesta descifrada disponible para mostrar.");
            FileLogger.logWarning("⚠️ No hay respuesta descifrada disponible para mostrar.");
        }
    }
}
