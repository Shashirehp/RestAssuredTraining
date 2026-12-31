package tests.samples;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class UpdateUserTest {

    @Test
    public void updateUser() {

        String requestBody = """
                {
                "id":1,
                    "name": "Rahul",
                    "username": "rahul123",
                    "email": "rahul@gmail.com"
                }
                """;

        given()
                .header("Content-Type", "application/json")
                .body(requestBody)

                .when()
                .put("https://jsonplaceholder.typicode.com/users/1")

                .then()
                .statusCode(200)
                .body("name", equalTo("Rahul"))
                .body("email", equalTo("rahul@gmail.com"))
                .log().all();
    }
}


