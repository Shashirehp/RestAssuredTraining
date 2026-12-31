package tests.samples;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class SchemaValidationTest {

    @Test
    public void validateUserSchema() {

        given()

                .when()
                .get("https://jsonplaceholder.typicode.com/users/1")

                .then()
                .statusCode(200)
                .body(
                        matchesJsonSchemaInClasspath(
                                "user-schema.json"
                        )
                );
    }
}
