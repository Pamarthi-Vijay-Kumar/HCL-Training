package tests;


import org.testng.annotations.Test;


import configuration.Config;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class TaskA extends Config {

    @Test(groups = {"Smoke", "Positive"})
    public void verifyHealth(){
        when().get("/ping")
                .then()
                .statusCode(201)
                .body(equalTo("Created"))
                .log().all();
    }
}
