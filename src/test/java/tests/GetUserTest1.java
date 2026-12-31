package tests;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import utils.ApiUtils;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class GetUserTest1 extends BaseTest {

    @Test
    public void getUser() {

        Response response = ApiUtils.get("/users/1");

        System.out.println("Status Code: " + response.statusCode());

        System.out.println("Response Headers:");
        System.out.println(response.getHeaders());

        System.out.println("Response Body:");
        System.out.println(response.asPrettyString());
    }
}
