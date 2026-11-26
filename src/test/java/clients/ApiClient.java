package clients;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import specifications.ApiSpecifications;
import utils.TokenManager;

import static io.restassured.RestAssured.given;

public class ApiClient {
    private static RequestSpecification getRequestSpec(boolean authenticated) {
        return authenticated
                ? ApiSpecifications.authenticatedRequestSpec()
                : ApiSpecifications.requestSpec();
    }

    public static Response get(String endpoint, boolean authenticated) {
        return given()
                .spec(getRequestSpec(authenticated))
            .when()
                .get(endpoint)
            .then()
                .extract().response();
    }

    public static Response getWithToken(String endpoint, String token) {
        return given()
                .spec(ApiSpecifications.requestSpec())
                .auth().oauth2(token)
            .when()
                .get(endpoint)
            .then()
                .extract().response();
    }

    public static Response post(String endpoint, Object requestBody, boolean authenticated) {
        return given()
                .spec(getRequestSpec(authenticated))
                .body(requestBody)
            .when()
                .post(endpoint)
            .then()
                .extract().response();
    }

    public static Response put(String endpoint, Object requestBody, boolean authenticated) {
        return given()
                .spec(getRequestSpec(authenticated))
                .body(requestBody)
            .when()
                .put(endpoint)
            .then()
                .extract().response();
    }

    public static Response patch(String endpoint, Object requestBody, boolean authenticated) {
        return given()
                .spec(getRequestSpec(authenticated))
                .body(requestBody)
            .when()
                .patch(endpoint)
            .then()
                .extract().response();
    }

    public static Response delete(String endpoint, boolean authenticated) {
        return given()
                .spec(getRequestSpec(authenticated))
            .when()
                .delete(endpoint)
            .then()
                .extract().response();
    }
}
