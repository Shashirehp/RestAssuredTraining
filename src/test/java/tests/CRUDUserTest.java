package tests;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import utils.ApiUtils;

import static org.hamcrest.Matchers.*;

public class CRUDUserTest extends BaseTest {

    // POST
    @Test(priority = 1)
    public void createUser() {
        System.out.println(
                "Running: " + Thread.currentThread().getName()
        );

        String requestBody = """
                {
                    "name": "Rahul",
                    "username": "rahul123",
                    "email": "rahul@gmail.com"
                }
                """;

        Response response = ApiUtils.post("/users", requestBody);

        response.then()
                .statusCode(201)
                .body("name", equalTo("Rahul"))
                .body("email", equalTo("rahul@gmail.com"));

        int userId = response.path("id");

        System.out.println("Created User ID: " + userId);
    }

    // GET
    @Test(priority = 2)
    public void getUser() {
        System.out.println(
                "Running: " + Thread.currentThread().getName()
        );

        Response response = ApiUtils.get("/users/1");

        response.then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("name", notNullValue());
    }

    // PUT
    @Test(priority = 3)
    public void updateUser() {
        System.out.println(
                "Running: " + Thread.currentThread().getName()
        );

        String requestBody = """
                {
                    "id": 1,
                    "name": "Rahul",
                    "username": "rahul123",
                    "email": "rahul@gmail.com"
                }
                """;

        Response response = ApiUtils.put("/users/1", requestBody);

        response.then()
                .statusCode(200)
                .body("name", equalTo("Rahul"));
    }

    // PATCH
    @Test(priority = 4)
    public void patchUser() {
        System.out.println(
                "Running: " + Thread.currentThread().getName()
        );
        String requestBody = """
                {
                    "email": "rahul.updated@gmail.com"
                }
                """;

        Response response = ApiUtils.patch("/users/1", requestBody);

        response.then()
                .statusCode(200)
                .body("email", equalTo("rahul.updated@gmail.com"));
    }

    // DELETE
    @Test(priority = 5)
    public void deleteUser() {
        System.out.println(
                "Running: " + Thread.currentThread().getName()
        );

        Response response = ApiUtils.delete("/users/1");

        response.then()
                .statusCode(200);
    }
}
