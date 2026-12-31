package tests;

import configuration.Config;
import org.json.simple.JSONObject;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class TaskE extends Config {

    String lastname = "Kumar" + System.currentTimeMillis();
    int id;

    @BeforeClass(alwaysRun = true)
    public void createData() {
        JSONObject request = new JSONObject();

        request.put("firstname", "Vijay");
        request.put("lastname", lastname);
        request.put("totalprice", 125);
        request.put("depositpaid", true);

        JSONObject dates = new JSONObject();

        dates.put("checkin", "2027-02-10");
        dates.put("checkout", "2027-02-13");

        request.put("bookingdates", dates);
        request.put("additionalneeds", "Breakfast");

        id = given()
                .body(request.toJSONString())
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .extract().path("bookingid");
    }

    @Test(groups = {"Positive"})
    public void searchByName() {
        given()
                .queryParam("firstname", "Vijay")
                .queryParam("lastname", lastname)
                .when()
                .get("/booking")
                .then()
                .statusCode(200)
                .body("bookingid", hasItem(id))
                .log().all();
    }

    @Test(groups = {"Negative"})
    public void searchUnknownName() {
        given()
                .queryParam("lastname", "Nobody" + lastname)
                .when()
                .get("/booking")
                .then()
                .statusCode(200)
                .body("bookingid", empty())
                .log().all();
    }

    @Test(groups = {"Negative"})
    public void searchSpecialCharacters() {
        given()
                .queryParam("lastname", "%&*' OR 1=1")
                .when()
                .get("/booking")
                .then()
                .statusCode(200)
                .body("bookingid", empty())
                .log().all();
    }

    @Test(groups = {"Positive"})
    public void searchByCheckin() {
        given()
                .queryParam("lastname", lastname)
                .queryParam("checkin", "2027-02-09")
                .when()
                .get("/booking")
                .then()
                .statusCode(200)
                .body("bookingid", hasItem(id))
                .log().all();
    }

    // the docs say "on or after", but the same day is not returned
    @Test(groups = {"Negative"})
    public void searchByCheckinSameDay() {
        given()
                .queryParam("lastname", lastname)
                .queryParam("checkin", "2027-02-10")
                .when()
                .get("/booking")
                .then()
                .statusCode(200)
                .body("bookingid", not(hasItem(id)))
                .log().all();
    }

    // the docs say "on or after", but this filter returns earlier checkouts
    @Test(groups = {"Negative"})
    public void searchByCheckout() {
        given()
                .queryParam("lastname", lastname)
                .queryParam("checkout", "2027-02-14")
                .when()
                .get("/booking")
                .then()
                .statusCode(200)
                .body("bookingid", hasItem(id))
                .log().all();
    }

    @Test(groups = {"Negative"})
    public void searchInvalidDate() {
        given()
                .queryParam("checkin", "abc")
                .when()
                .get("/booking")
                .then()
                .statusCode(500)
                .log().all();
    }
}
