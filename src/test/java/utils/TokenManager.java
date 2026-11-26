package utils;

import config.ConfigReader;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class TokenManager {
    /*
    What is grant_type?
    grant_type tells the authorization server which OAuth 2.0 flow you want to use to obtain an access token.

    Think of it as telling the server how you intend to authenticate.

    For example:
    Grant type	Purpose
    client_credentials - Machine-to-machine authentication using client ID and secret
    authorization_code - User authenticates and authorizes an application
    refresh_token - Obtain a new access token using a refresh token
     */

    private static String accessToken;
    private static int tokenGenerationCount = 0;
    private static long tokenExpiryTime;

    private static void generateToken() {
        String tokenUrl = ConfigReader.getProperty("token.url");
        String clientId = ConfigReader.getProperty("client.id");
        String clientSecret = ConfigReader.getProperty("client.secret");

        Response response = given()
                .contentType("application/x-www-form-urlencoded")
                .formParam("grant_type", "client_credentials")
                .formParam("client_id", clientId)
                .formParam("client_secret", clientSecret)
            .when()
                .post(tokenUrl)
            .then()
                .extract().response();

        if (response.getStatusCode() != 200) {
            throw new RuntimeException("Token generation failed with HTTP status " + response.getStatusCode());
        }
        String accessTokenDummy = response.jsonPath().getString("access_token");
        if (accessTokenDummy == null || accessTokenDummy.isBlank()) {
            throw new RuntimeException("Access token missing from response");
        }

        long expiresIn = response.jsonPath().getLong("expires_in");
        if (expiresIn <= 60) {
            throw new RuntimeException("Invalid or insufficient token expiry");
        }
        long newExpiryTime = System.currentTimeMillis() + (expiresIn * 1000L);

        accessToken = accessTokenDummy;
        tokenExpiryTime = newExpiryTime;
        tokenGenerationCount++;
    }

    /*
    I used synchronized token retrieval to make token generation thread-safe during parallel execution.
    When multiple tests detect an expired token, synchronization ensures only one thread generates a new token.
    Subsequent threads reuse the refreshed token instead of generating duplicate tokens.
     */
    public static synchronized String getToken() {
        if (accessToken == null || accessToken.isBlank() || isTokenExpired()) {
            generateToken();
        }
        return accessToken;
    }

    private static boolean isTokenExpired() {
        return tokenExpiryTime <= System.currentTimeMillis() + 60_000;
    }
}
