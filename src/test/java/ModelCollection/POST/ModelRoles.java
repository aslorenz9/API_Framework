package ModelCollection.POST;

    import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.json.simple.JSONObject;
import org.testng.Assert;

public class ModelRoles {

     /* Body JSON Request Model
{
    "name": "",
    "is_active": false
}
    */
 public ModelRoles(){

     return;
    }

    private JSONObject GET() {
      JSONObject jsonObject  = new JSONObject();
          //GIVEN
          RestAssured.given()
               .contentType(ContentType.JSON).body(jsonObject)
                   .log().all()
                      // WHEN
                         .when()
                             .get()
                                 .then().log().all()
               .extract().response();
        return jsonObject;
    }

    public void get(){
       this.GET();
        return;
    }
    public void AssertApiRoles(){
            //Validaciones del BodyJSON a consumir.
            Assert.assertEquals("","");
        return;
    }
}




