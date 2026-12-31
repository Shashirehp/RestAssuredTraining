package tests.samples;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class GetUserById {

    @Test
    public void getUserById() {
        given()
                .pathParams("userId", 2)
                .when()
                .get("https://jsonplaceholder.typicode.com/users/{userId}")
                .then().statusCode(200)
                .body("id", equalTo(2))
                .log().all();
    }

    //Query parameters
    @Test
    public void getUserByCity() {

        given()
                .queryParam("address.city", "Gwenborough")
                .when()
                .get("https://jsonplaceholder.typicode.com/users")
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0))
                .log().all();
    }

    //Authentication
    @Test
    public void getUserWithToken() {

        given()
                .header("Authorization",
                        "Bearer YOUR_ACCESS_TOKEN")

                .when()
                .get("https://example.com/api/users")

                .then()
                .statusCode(200);
    }

    //response time validations
    @Test
    public void validateResponseTime() {

        given()

                .when()
                .get("https://jsonplaceholder.typicode.com/users/1")

                .then()
                .statusCode(200)
                .time(lessThan(3000L));
    }


}

