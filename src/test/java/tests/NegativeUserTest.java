package tests;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import utils.ApiUtils;
import utils.ResponseUtils;

public class NegativeUserTest extends BaseTest {

    @Test
    public void verifyInvalidUser() {
        System.out.println(
                "Running: " + Thread.currentThread().getName()
        );

        ApiUtils.get("/users/9999")
                .then()
                .statusCode(404)
                .log().all();
    }

    //or
    @Test
    public void verifyInvalidUser1() {
        System.out.println(
                "Running: " + Thread.currentThread().getName()
        );

        Response response = ApiUtils.get("/users/9999");

        ResponseUtils.validateStatusCode(response, 404);

        response.then().log().all();
    }
}

