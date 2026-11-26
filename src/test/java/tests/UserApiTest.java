package tests;

import base.BaseApiTest;
import models.UserPOJO;
import org.testng.Assert;
import org.testng.annotations.Test;
import specifications.ApiSpecifications;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;

public class UserApiTest extends BaseApiTest {
    @Test
    public void getUserDetails() {
        given()
            .spec(ApiSpecifications.requestSpec())
        .when()
            .get("/users/1")
        .then()
            .spec(ApiSpecifications.responseSpec())
            .body("id", equalTo(1))
            .body("name", equalTo("Leanne Graham"))
            .body("username", equalTo("Bret"))
            .body("email", equalTo("Sincere@april.biz"));
    }

    @Test
    public void getAllUsers() {
        given()
            .spec(ApiSpecifications.requestSpec())
        .when()
            .get("/users")
        .then()
            .spec(ApiSpecifications.responseSpec())
            .body("$", hasSize(10));
    }

    @Test
    public void getUserPOJO() {
        UserPOJO response = given()
                .spec(ApiSpecifications.requestSpec())
            .when()
                .get("/users/1")
            .as(UserPOJO.class);

        Assert.assertEquals(response.getId(), 1);
        Assert.assertEquals(response.getUserName(), "Bret");
    }
}
