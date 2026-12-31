package tests;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import payload.UserPayload;
import utils.ApiUtils;

import static org.hamcrest.Matchers.equalTo;
import static org.testng.Assert.assertEquals;

public class CreateUserTest1 extends BaseTest {

    @Test
    public void createUser() {
        System.out.println(
                "Running: " + Thread.currentThread().getName()
        );

        UserPayload user = new UserPayload(
                "Rahul",
                "rahul123",
                "rahul@gmail.com"
        );

        Response response = ApiUtils.post("/users", user);

        response.then()
                .statusCode(201)
                .body("name", equalTo("Rahul"))
                .body("username", equalTo("rahul123"))
                .body("email", equalTo("rahul@gmail.com"))
                .log().all();

        assertEquals(response.statusCode(), 201);
    }
}
