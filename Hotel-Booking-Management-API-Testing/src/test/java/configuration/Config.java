package configuration;

import org.testng.annotations.BeforeClass;
import static io.restassured.RestAssured.*;

public class Config {

    String baseurl = "https://restful-booker.herokuapp.com";

    @BeforeClass
    public void setUp() {
        baseURI = System.getProperty("baseUrl", baseurl);

        // reset first, otherwise the Accept header is added again for every class
        requestSpecification = null;
        requestSpecification = given()
                .contentType("application/json")
                .accept("application/json");
    }
}
