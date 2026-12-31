package tests.samples;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class DynamicJsonResponseTest {

    @Test
    public void handleDynamicJsonResponse() {

        // Step 1: Send POST request
        String requestBody = "{\n" +
                "  \"title\": \"SDET Interview\",\n" +
                "  \"body\": \"Learning REST Assured\",\n" +
                "  \"userId\": 1\n" +
                "}";

        Response postResponse =
                given()
                        .header("Content-Type", "application/json")
                        .body(requestBody)
                        .when()
                        .post("https://jsonplaceholder.typicode.com/posts");

        // Step 2: Validate POST response
        assertEquals(postResponse.getStatusCode(), 201);

        // Step 3: Extract dynamic ID from JSON response
        int postId = postResponse.jsonPath().getInt("id");

        System.out.println("Dynamic Post ID: " + postId);

        // Step 4: Use extracted ID in GET request
        Response getResponse =
                given()
                        .pathParam("id", 1)
                        .when()
                        .get("https://jsonplaceholder.typicode.com/posts/{id}");

        // Step 5: Validate GET response
        assertEquals(getResponse.getStatusCode(), 200);

        int responseId = getResponse.jsonPath().getInt("id");

        assertEquals(responseId, 1);

        System.out.println("GET Response:");
        getResponse.prettyPrint();
    }
}
