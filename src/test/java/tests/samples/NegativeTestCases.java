package tests.samples;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class NegativeTestCases {

    @Test
    public void invalidUserId() {

        given()

                .when()
                .get("https://jsonplaceholder.typicode.com/users/9999")

                .then()
                .statusCode(404);
    }
    @Test
    public void missingRequiredField() {

        String requestBody = """
        {
            "email": "test@gmail.com"
        }
        """;

        given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post("https://api.example.com/register")
                .then()
                .statusCode(400);
    }
    @Test
    public void invalidToken() {

        given()
                .header("Authorization", "Bearer invalid_token")
                .when()
                .get("https://api.example.com/profile")
                .then()
                .statusCode(401);
    }
    @Test
    public void insufficientPermission() {

        given()
                .header("Authorization", "Bearer valid_user_token")
                .when()
                .get("https://api.example.com/admin/users")
                .then()
                .statusCode(403);
    }
    @Test
    public void invalidJson() {

        String requestBody = """
        {
            "name": "John",
            "email": "john@gmail.com",
        """;

        given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post("https://api.example.com/users")
                .then()
                .statusCode(400);
    }

}
