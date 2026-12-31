package tests.samples;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DeleteUserTest {

    @Test
    public void deleteUser() {

        given()

                .when()
                .delete("https://jsonplaceholder.typicode.com/users/1")

                .then()
                .statusCode(200)
                .log().all();
    }
}
