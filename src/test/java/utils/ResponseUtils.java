package utils;

import io.restassured.response.Response;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

public class ResponseUtils {

    // Validate status code
    public static void validateStatusCode(
            Response response, int expectedStatusCode) {

        assertEquals(
                response.statusCode(),
                expectedStatusCode,
                "Unexpected API status code"
        );
    }

    // Validate response value
    public static void validateResponseValue(
            Response response,
            String jsonPath,
            Object expectedValue) {

        assertEquals(
                response.path(jsonPath),
                expectedValue,
                "Response value mismatch at: " + jsonPath
        );
    }

    // Validate that a response field is not null
    public static void validateNotNull(
            Response response, String jsonPath) {

        assertNotNull(
                response.path(jsonPath),
                "Response field is null: " + jsonPath
        );
    }
}
