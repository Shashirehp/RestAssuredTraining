package tests.samples;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ResponseExtractionTest {

    @Test
    public void extractUserId() {

        String requestBody = """
        {
            "name": "TestQA",
            "username": "testqa123",
            "email": "testqa@gmail.com"
        }
        """;

        int userId =

                given()
                        .header("Content-Type", "application/json")
                        .body(requestBody)

                        .when()
                        .post("https://jsonplaceholder.typicode.com/users")

                        .then()
                        .statusCode(201)
                        .body("name", equalTo("TestQA"))
                        .extract()
                        .path("id");

        System.out.println("Generated User ID: " + userId);
    }
}
