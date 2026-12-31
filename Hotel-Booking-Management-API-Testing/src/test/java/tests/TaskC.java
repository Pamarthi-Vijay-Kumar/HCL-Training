package tests;

import configuration.Configuration;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class TaskC extends Configuration {

    @SuppressWarnings("unchecked")
    @Test(groups = {"Smoke", "Positive", "Authentication"})
    public void validLogin() {

        JSONObject request = new JSONObject();

        request.put("username", "admin");
        request.put("password", "password123");

        // only the status line is logged, so the token stays out of reports
        given()
                .body(request.toJSONString())
                .when()
                .post("/auth")
                .then()
                .statusCode(200)
                .body("token", not(emptyOrNullString()))
                .log().status();
    }

    @SuppressWarnings("unchecked")
    @Test(groups = {"Negative", "Authentication"})
    public void invalidLogin() {

        JSONObject request = new JSONObject();

        request.put("username", "admin");
        request.put("password", "wrong");

        given()
                .body(request.toJSONString())
                .when()
                .post("/auth")
                .then()
                .statusCode(200)
                .body("reason", equalTo("Bad credentials"))
                .log().all();
    }

    @Test(groups = {"Negative", "Authentication"})
    public void missingCredentials() {
        given()
                .body("{}")
                .when()
                .post("/auth")
                .then()
                .statusCode(200)
                .body("reason", equalTo("Bad credentials"))
                .log().all();
    }
}
