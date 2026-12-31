package tests.samples;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class CreateUserTest {

    @Test
    public void createUser() {

        String requestBody = """
                {
                    "name": "TestQA",
                    "username": "rahul123",
                    "email": "rahul@gmail.com"
                }
                """;

        given()
                .header("Content-Type", "application/json")
                .body(requestBody)

                .when()
                .post("https://jsonplaceholder.typicode.com/users")

                .then()
                .statusCode(201)
                .body("name", equalTo("TestQA"))
                .body("username", equalTo("rahul123"))
                .body("email", equalTo("rahul@gmail.com"))
                .log().all();
    }
}
