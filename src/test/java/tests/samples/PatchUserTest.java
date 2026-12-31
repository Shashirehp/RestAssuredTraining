
package tests.samples;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PatchUserTest {

    @Test
    public void patchUser() {

        String requestBody = """
                {
                    "email": "newrahul@gmail.com"
                }
                """;

        given()
                .header("Content-Type", "application/json")
                .body(requestBody)

                .when()
                .patch("https://jsonplaceholder.typicode.com/users/1")

                .then()
                .statusCode(200)
                .body("email", equalTo("newrahul@gmail.com"))
                .log().all();
    }
}
