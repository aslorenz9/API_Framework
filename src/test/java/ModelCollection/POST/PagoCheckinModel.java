package ModelCollection.POST;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import util.Constant;

public class PagoCheckinModel {

    public Response enviarXMLCifrado(String xmlCifradoConData0) {
        try {
            // Mandar como application/x-www-form-urlencoded, campo: xml
            return RestAssured.given()
                    .baseUri(Constant.API_PAGO_CIFRADO)
                    .contentType("application/x-www-form-urlencoded") // importante
                    .formParam("xml", xmlCifradoConData0) // igual que usar URLEncoder en Java clásico
                    .log().all()
                    .when()
                    .post()
                    .then()
                    .log().all()
                    .extract().response();

        } catch (Exception e) {
            throw new RuntimeException("❌ Error al enviar el XML cifrado: " + e.getMessage(), e);
        }
    }
}
