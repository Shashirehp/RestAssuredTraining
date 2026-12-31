package utils;

import base.BaseTest;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class ApiUtils {

    private static RequestSpecification getSpec() {
        return new BaseTest().getRequestSpec();
    }

    // GET
    public static Response get(String endpoint) {
        return given()
                .spec(getSpec())
                .header("Accept", "application/json")
                .header("User-Agent", "Mozilla/5.0")
                .log().all()
                .when()
                .get(endpoint);
    }

    // POST
    public static Response post(String endpoint, Object payload) {
        return given()
                .spec(getSpec())
                .body(payload)
                .when()
                .post(endpoint);
    }

    // PUT
    public static Response put(String endpoint, Object payload) {
        return given()
                .spec(getSpec())
                .body(payload)
                .when()
                .put(endpoint);
    }

    // PATCH
    public static Response patch(String endpoint, Object payload) {
        return given()
                .spec(getSpec())
                .body(payload)
                .when()
                .patch(endpoint);
    }

    // DELETE
    public static Response delete(String endpoint) {
        return given()
                .spec(getSpec())
                .when()
                .delete(endpoint);
    }
}
