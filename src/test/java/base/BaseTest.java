package base;

import config.ConfigReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    private static final ThreadLocal<RequestSpecification> requestSpec =
            new ThreadLocal<>();

    @BeforeMethod
    public void setup() {

        RequestSpecification spec = new RequestSpecBuilder()
                .setBaseUri(ConfigReader.getProperty("base.url"))
                .setContentType(ContentType.JSON)
                .build();

        requestSpec.set(spec);
    }

    public RequestSpecification getRequestSpec() {
        return requestSpec.get();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        requestSpec.remove();
    }
}
