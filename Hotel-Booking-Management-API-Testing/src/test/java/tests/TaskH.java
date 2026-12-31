package tests;

import configuration.Config;
import org.json.simple.JSONObject;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class TaskH extends Config {

    @DataProvider(name = "validData")
    public Object[][] validData() {
        return new Object[][]{
                {"Vijay", "Kumar", 125, true, "2027-02-10", "2027-02-13", "Breakfast"},
                {"Asha", "Tester", 300, false, "2027-03-01", "2027-03-05", "Late checkout"},
                {"Ravi", "Sharma", 80, true, "2027-04-15", "2027-04-16", "Airport pickup"},
                {"Anne-Marie", "O'Neil", 540, true, "2027-05-20", "2027-05-27", "Lunch"},
                {"Meera", "Nair", 100000, false, "2027-12-30", "2028-01-02", "Dinner"}
        };
    }

    @SuppressWarnings("unchecked")
    @Test(dataProvider = "validData", groups = {"Positive", "CRUD"})
    public void createValidBooking(String firstname, String lastname, int price, boolean deposit,
                                   String checkin, String checkout, String needs) {

        JSONObject request = new JSONObject();

        request.put("firstname", firstname);
        request.put("lastname", lastname);
        request.put("totalprice", price);
        request.put("depositpaid", deposit);

        JSONObject dates = new JSONObject();

        dates.put("checkin", checkin);
        dates.put("checkout", checkout);

        request.put("bookingdates", dates);
        request.put("additionalneeds", needs);

        given()
                .body(request.toJSONString())
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .body("booking.firstname", equalTo(firstname))
                .body("booking.lastname", equalTo(lastname))
                .body("booking.totalprice", equalTo(price))
                .body("booking.depositpaid", equalTo(deposit))
                .body("booking.bookingdates.checkin", equalTo(checkin))
                .body("booking.bookingdates.checkout", equalTo(checkout))
                .body("booking.additionalneeds", equalTo(needs))
                .log().all();
    }

    // Each row: field to change, new value (null removes it), observed status.
    // Rows with status 200 show missing validation in the API.
    @DataProvider(name = "edgeData")
    public Object[][] edgeData() {
        return new Object[][]{
                {"firstname", null, 500},
                {"lastname", null, 500},
                {"totalprice", null, 500},
                {"firstname", 12345, 500},
                {"firstname", "", 200},
                {"totalprice", -50, 200},
                {"totalprice", 0, 200},
                {"totalprice", "abc", 200},
                {"depositpaid", "no", 200}
        };
    }

    @SuppressWarnings("unchecked")
    @Test(dataProvider = "edgeData", groups = {"Negative"})
    public void createEdgeBooking(String field, Object value, int status) {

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

        if (value == null) {
            request.remove(field);
        } else {
            request.put(field, value);
        }

        given()
                .body(request.toJSONString())
                .when()
                .post("/booking")
                .then()
                .statusCode(status)
                .log().all();
    }
}
