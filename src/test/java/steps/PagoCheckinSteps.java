package steps;

import ModelCollection.POST.PagoCheckinModel;
import data.XmlBuilder;
import dataprovider.CsvDataReader;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import util.AESEncryption;
import util.Constant;
import util.FileLogger;

import java.util.List;

import static steps.Hooks.scenarioTest;

public class PagoCheckinSteps {

    private String xmlClaro;
    private String xmlCifrado;
    private String data0;
    private Response respuesta;
    private String respuestaEnClaro;

    /*@Given("tengo los datos de entrada para generar el XML desde el archivo CSV")
    public void cargarDatosDesdeCSV() throws Exception {
        try {
        List<String[]> registros = CsvDataReader.leerDatos("data/dt_checkin.csv");
        String[] campos = registros.get(0); // solo el primer registro para el ejemplo

        data0 = campos[0];
        xmlClaro = XmlBuilder.AES_CHECKIN(
                campos[1], campos[2], campos[3], campos[4], // idCompany, idBranch, user, pwd, merchant
                campos[5], campos[6], campos[7], campos[8], campos[9], campos[10], // reference, name, number, expMonth, expYear, cvv
                campos[11], campos[12], campos[13], campos[14], campos[15] // amount, currency, type, room
        );
        System.out.println("📝 XML Claro:\n" + xmlClaro);
            scenarioTest.info("Generacion del XML exitoso");
        } catch (Exception e) {
            scenarioTest.fail("Fallo al generar XML: " + e.getMessage());
            throw e;
        }
    }

    @When("genero el XML y lo cifro con AES")
    public void cifrarXML() throws Exception {
        try {
        xmlCifrado = AESEncryption.encrypt(xmlClaro, Constant.AES_KEY);
        System.out.println("📦 XML Cifrado:\n" + xmlCifrado);
            scenarioTest.info("Cifrado del XML exitoso");
        } catch (Exception e) {
            scenarioTest.fail("Fallo al cifrar XML: " + e.getMessage());
            throw e;
        }
    }

    @When("envío el XML cifrado al servicio")
    public void enviarXMLAlServicio() {
        try {
        String estructuraFinal = "<pgs><data0>" + data0 + "</data0><data>" + xmlCifrado + "</data></pgs>";
        PagoCheckinModel pago = new PagoCheckinModel();
        respuesta = pago.enviarXMLCifrado(estructuraFinal);
            scenarioTest.info("Envío del XML exitoso");
        } catch (Exception e) {
            scenarioTest.fail("Fallo al enviar XML: " + e.getMessage());
            throw e;
        }
    }

    @Then("la respuesta descifrada debe ser válida y mostrarse en consola")
    public void validarRespuesta() throws Exception {
        try {
        assert respuesta.getStatusCode() == 200 : "❌ Código inesperado: " + respuesta.getStatusCode();
        String cifrada = respuesta.getBody().asString();
        respuestaEnClaro = AESEncryption.decrypt(cifrada, Constant.AES_KEY);
        FileLogger.guardarResultado(xmlClaro, respuestaEnClaro);
        System.out.println("🔓 Respuesta Descifrada:\n" + respuestaEnClaro);
            scenarioTest.info("Se recibe repsuesta exitosa del servicio");
        } catch (Exception e) {
            scenarioTest.fail("Fallo al al recibir la respuesta de la peticion al servicio XML: " + e.getMessage());
            throw e;
        }

    }*/
}
