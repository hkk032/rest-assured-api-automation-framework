package specifications;

import config.ConfigReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import utils.TokenManager;

import static io.restassured.RestAssured.given;

public class ApiSpecifications {

    public static RequestSpecification authenticatedRequestSpec() {
        return given()
                .spec(requestSpec())
                .auth()
                .oauth2(TokenManager.getToken());
    }

    public static RequestSpecification requestSpec() {
        String environment = System.getProperty("environment", ConfigReader.getProperty("environment"));
        String baseUrl = ConfigReader.getProperty(environment + ".base.url");
        return new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .setContentType(ContentType.JSON)
                .addHeader("Accept", "application/json")
                .build();
    }

    public static ResponseSpecification responseSpec() {
        return new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType(ContentType.JSON)
                .build();
    }
}
