package tests;

import base.BaseApiTest;
import clients.ApiClient;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import specifications.ApiSpecifications;
import utils.TokenManager;

import java.lang.reflect.Field;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;

public class AuthenticatedAPITest extends BaseApiTest {
    @Test
    public void checkToken() {
        String token = TokenManager.getToken();
        Assert.assertNotNull(token, "Access token should not be null");
        Assert.assertFalse(token.isBlank(), "Access token should not be blank");
    }

    @Test
    public void checkProtectedToken() {
        Response response = ApiClient.get("/auth/protected/oauth2", true);
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void checkMissingToken() {
        Response response = ApiClient.get("/auth/protected/oauth2", false);
        Assert.assertEquals(response.getStatusCode(), 401, "Request without a Bearer token should be unauthorized"
        );
    }

    @Test
    public void checkInvalidToken() {
        Response response = ApiClient.getWithToken("/auth/protected/oauth2", "invalid-token");
        Assert.assertEquals(response.statusCode(), 401);
    }

    @Test
    public void checkTokenRefresh() throws NoSuchFieldException, IllegalAccessException {
        /*
        Reflection allows Java to inspect and access private fields and methods at runtime.
        For this particular test, we can use reflection to simulate token expiry without waiting for the actual expiry duration.
         */
        String token = TokenManager.getToken();
        Field tokenCount = TokenManager.class.getDeclaredField("tokenGenerationCount");
        tokenCount.setAccessible(true);
        int tokenGenerationCount = tokenCount.getInt(null);
        Field expiryField = TokenManager.class.getDeclaredField("tokenExpiryTime");
        expiryField.setAccessible(true);
        expiryField.setLong(null, System.currentTimeMillis() - 1000);

        token = TokenManager.getToken();
        Assert.assertNotNull(token);
        Assert.assertFalse(token.isBlank());
        int secondTokenGenerationCount = tokenCount.getInt(null);
        Assert.assertTrue(secondTokenGenerationCount > tokenGenerationCount, "Token should be regenerated after expiry");
    }
}
