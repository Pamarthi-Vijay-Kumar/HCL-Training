package tests;

import configuration.Config;
import org.json.simple.JSONObject;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class TaskF extends Config {

    String token;
    int id;

    @SuppressWarnings("unchecked")
    @BeforeClass(alwaysRun = true)
    public void createData() {
        JSONObject login = new JSONObject();
        login.put("username", "admin");
        login.put("password", "password123");

        token = given()
                .body(login.toJSONString())
                .when()
                .post("/auth")
                .then()
                .statusCode(200)
                .extract().path("token");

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

        id = given()
                .body(request.toJSONString())
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .extract().path("bookingid");
    }

    @Test(groups = {"Negative", "Authentication"})
    public void updateWithoutToken() {
        given()
                .pathParam("id", id)
                .body("{}")
                .when()
                .put("/booking/{id}")
                .then()
                .statusCode(403)
                .log().all();
        given()
                .pathParam("id", id)
                .body("{}")
                .when()
                .patch("/booking/{id}")
                .then()
                .statusCode(403)
                .log().all();
        given()
                .pathParam("id", id)
                .when()
                .delete("/booking/{id}")
                .then()
                .statusCode(403)
                .log().all();
    }

    @Test(groups = {"Negative", "Authentication"})
    public void updateWithInvalidToken() {
        given()
                .cookie("token", "abc123")
                .pathParam("id", id)
                .body("{}")
                .when()
                .put("/booking/{id}")
                .then()
                .statusCode(403)
                .log().all();
        given()
                .cookie("token", "abc123")
                .pathParam("id", id)
                .body("{}")
                .when()
                .patch("/booking/{id}")
                .then()
                .statusCode(403)
                .log().all();
        given()
                .cookie("token", "abc123")
                .pathParam("id", id)
                .when()
                .delete("/booking/{id}")
                .then()
                .statusCode(403)
                .log().all();
    }

    @Test(groups = {"Smoke", "CRUD", "Positive"})
    public void updateBooking() {

        JSONObject request = new JSONObject();

        request.put("firstname", "Ravi");
        request.put("lastname", "Sharma");
        request.put("totalprice", 450);
        request.put("depositpaid", false);

        JSONObject dates = new JSONObject();

        dates.put("checkin", "2027-06-01");
        dates.put("checkout", "2027-06-05");

        request.put("bookingdates", dates);
        request.put("additionalneeds", "Dinner");

        given()
                .cookie("token", token)
                .pathParam("id", id)
                .body(request.toJSONString())
                .when()
                .put("/booking/{id}")
                .then()
                .statusCode(200)
                .log().all();
        given()
                .pathParam("id", id)
                .when()
                .get("/booking/{id}")
                .then()
                .statusCode(200)
                .body("firstname", equalTo("Ravi"))
                .body("lastname", equalTo("Sharma"))
                .body("totalprice", equalTo(450))
                .body("depositpaid", equalTo(false))
                .body("bookingdates.checkin", equalTo("2027-06-01"))
                .body("bookingdates.checkout", equalTo("2027-06-05"))
                .body("additionalneeds", equalTo("Dinner"))
                .log().all();
    }

    @SuppressWarnings("unchecked")
    @Test(groups = {"Smoke", "CRUD", "Positive"}, dependsOnMethods = "updateBooking")
    public void partialUpdateBooking() {

        JSONObject request = new JSONObject();

        request.put("firstname", "Kiran");
        request.put("totalprice", 500);

        given()
                .cookie("token", token)
                .pathParam("id", id)
                .body(request.toJSONString())
                .when()
                .patch("/booking/{id}")
                .then()
                .statusCode(200)
                .log().all();
        given()
                .pathParam("id", id)
                .when()
                .get("/booking/{id}")
                .then()
                .statusCode(200)
                .body("firstname", equalTo("Kiran"))
                .body("lastname", equalTo("Sharma"))
                .body("totalprice", equalTo(500))
                .body("depositpaid", equalTo(false))
                .body("bookingdates.checkin", equalTo("2027-06-01"))
                .body("bookingdates.checkout", equalTo("2027-06-05"))
                .body("additionalneeds", equalTo("Dinner"))
                .log().all();
    }

    @Test(groups = {"Smoke", "CRUD", "Positive"}, dependsOnMethods = "partialUpdateBooking")
    public void deleteBooking() {
        given()
                .cookie("token", token)
                .pathParam("id", id)
                .when()
                .delete("/booking/{id}")
                .then()
                .statusCode(201)
                .log().all();
        given()
                .pathParam("id", id)
                .when()
                .get("/booking/{id}")
                .then()
                .statusCode(404)
                .log().all();
    }

    @Test(groups = {"Negative", "CRUD"})
    public void updateUnknownBooking() {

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
                .cookie("token", token)
                .pathParam("id", 999999999)
                .body(request.toJSONString())
                .when()
                .put("/booking/{id}")
                .then()
                .statusCode(405)
                .log().all();
        given()
                .cookie("token", token)
                .pathParam("id", 999999999)
                .when()
                .delete("/booking/{id}")
                .then()
                .statusCode(405)
                .log().all();
    }
}
