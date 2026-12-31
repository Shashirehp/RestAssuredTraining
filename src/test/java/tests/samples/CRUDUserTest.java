
package tests.samples;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class CRUDUserTest {

    String baseUrl = "https://jsonplaceholder.typicode.com/users";

    // 1. POST - Create User
    @Test(priority = 1)
    public void createUser() {

        String requestBody = """
                {
                    "name": "Rahul",
                    "username": "rahul123",
                    "email": "rahul@gmail.com"
                }
                """;

        int userId = given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post(baseUrl)
                .then()
                .statusCode(201)
                .body("name", equalTo("Rahul"))
                .body("username", equalTo("rahul123"))
                .body("email", equalTo("rahul@gmail.com"))
                .body("id", notNullValue())
                .extract()
                .path("id");

        System.out.println("Created User ID: " + userId);
    }


    // 2. GET - Retrieve User
    @Test(priority = 2)
    public void getUser() {

        given()
                .when()
                .get(baseUrl + "/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("name", notNullValue())
                .body("email", containsString("@"));

    }


    // 3. PUT - Update Complete User
    @Test(priority = 3)
    public void updateUser() {

        String requestBody = """
                {
                    "id": 1,
                    "name": "Rahul",
                    "username": "rahul123",
                    "email": "rahul@gmail.com"
                }
                """;

        given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .put(baseUrl + "/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("name", equalTo("Rahul"))
                .body("username", equalTo("rahul123"))
                .body("email", equalTo("rahul@gmail.com"));

    }


    // 4. PATCH - Update Selected Fields
    @Test(priority = 4)
    public void patchUser() {

        String requestBody = """
                {
                    "email": "rahul.updated@gmail.com"
                }
                """;

        given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .patch(baseUrl + "/1")
                .then()
                .statusCode(200)
                .body("email", equalTo("rahul.updated@gmail.com"));

    }


    // 5. DELETE - Delete User
    @Test(priority = 5)
    public void deleteUser() {

        given()
                .when()
                .delete(baseUrl + "/1")
                .then()
                .statusCode(200);

    }

}
