package tests;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.ApiUtils;

import static org.hamcrest.Matchers.equalTo;

public class DataDrivenUserTest extends BaseTest {

    @DataProvider(name = "userData")
    public Object[][] userData() {

        return new Object[][] {
                {1, "Leanne Graham"},
                {2, "Ervin Howell"},
                {3, "Clementine Bauch"}
        };
    }

    @Test(dataProvider = "userData")
    public void verifyMultipleUsers(int userId, String expectedName) {
        System.out.println(
                "Running: " + Thread.currentThread().getName()
        );

        Response response = ApiUtils.get("/users/" + userId);

        response.then()
                .statusCode(200)
                .body("id", equalTo(userId))
                .body("name", equalTo(expectedName));

        System.out.println("Validated: " + expectedName);
    }
}