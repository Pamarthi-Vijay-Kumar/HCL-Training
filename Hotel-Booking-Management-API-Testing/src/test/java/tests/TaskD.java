package tests;

import configuration.Config;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class TaskD extends Config {

    @Test(groups = {"Smoke", "Positive", "CRUD"})
    public void createAndRetrieve() {

        JSONObject request = new JSONObject();

        request.put("firstname", "Vijay");
        request.put("lastname", "Kumar");
        request.put("totalprice", 125);
        request.put("depositpaid", true);

        JSONObject dates = new JSONObject();

        dates.put("checkin", "2027-02-10");
        dates.put("checkout", "2027-02-13");

        request.put("bookingdates", dates);
        request.put("additionalneeds", "Breakfast");

        int id = given()
                .body(request.toJSONString())
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .contentType(containsString("application/json"))
                .extract().path("bookingid");

        given()
                .pathParam("id", id)
                .when()
                .get("/booking/{id}")
                .then()
                .statusCode(200)
                .body("firstname", equalTo("Vijay"))
                .body("lastname", equalTo("Kumar"))
                .body("totalprice", equalTo(125))
                .body("depositpaid", equalTo(true))
                .body("bookingdates.checkin", equalTo("2027-02-10"))
                .body("bookingdates.checkout", equalTo("2027-02-13"))
                .body("additionalneeds", equalTo("Breakfast"))
                .log().all();
    }

    @Test(groups = {"Negative"})
    public void emptyBody() {
        given()
                .body("{}")
                .when()
                .post("/booking")
                .then()
                .statusCode(500)
                .log().all();
    }

    @Test(groups = {"Negative"})
    public void malformedJson() {
        given()
                .body("{\"firstname\": ")
                .when()
                .post("/booking")
                .then()
                .statusCode(400)
                .log().all();
    }

    // accepted by the API although it should be rejected
    @Test(groups = {"Negative"})
    public void checkoutBeforeCheckin() {
        given()
                .body("{\"firstname\":\"Vijay\",\"lastname\":\"Kumar\",\"totalprice\":125,\"depositpaid\":true,"
                        + "\"bookingdates\":{\"checkin\":\"2027-02-13\",\"checkout\":\"2027-02-10\"}}")
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .log().all();
    }

    // accepted by the API although it should be rejected
    @Test(groups = {"Negative"})
    public void invalidDateFormat() {
        given()
                .body("{\"firstname\":\"Vijay\",\"lastname\":\"Kumar\",\"totalprice\":125,\"depositpaid\":true,"
                        + "\"bookingdates\":{\"checkin\":\"abc\",\"checkout\":\"2027-02-13\"}}")
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .log().all();
    }
}
