package tests;

import configuration.Configuration;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class TestB extends Configuration {

    @Test(groups = {"Smoke", "Positive"})
    public void bookings(){
        when().get("/booking")
                .then()
                .statusCode(200)
                .contentType(containsString("application/json"))
                .body("bookingid", not(empty()))
                .log().all();
    }

    @Test(groups = {"Positive"})
    public void searchBooking() {
        given()
                .queryParam("firstname", "Vijay")
                .queryParam("lastname", "Kumar")
                .when()
                .get("/booking")
                .then()
                .statusCode(200)
                .log().all();
    }

    @Test(groups = {"Smoke", "Positive", "CRUD"})
    public void createBooking() {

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

        given()
                .body(request.toJSONString())
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .body("booking.firstname", equalTo("Vijay"))
                .body("booking.lastname", equalTo("Kumar"))
                .log().all();
    }

    @Test(groups = {"Positive", "CRUD"})
    public void getBookingById() {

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
                .extract().path("bookingid");

        given()
                .pathParam("id", id)
                .when()
                .get("/booking/{id}")
                .then()
                .statusCode(200)
                .body("firstname", equalTo("Vijay"))
                .log().all();
    }
}
