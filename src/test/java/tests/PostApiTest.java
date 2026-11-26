package tests;

import base.BaseApiTest;
import clients.ApiClient;
import io.restassured.response.Response;
import models.PostPOJO;
import models.TestDataPOJO;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import specifications.ApiSpecifications;
import utils.TestDataReader;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PostApiTest extends BaseApiTest {

    @DataProvider(name = "postIds")
    public Object[][] getPostIds() {
        return new Object[][] {
                {1},
                {2},
                {3}
        };
    }

    @Test
    public void verifyTestData() {

        TestDataPOJO data = TestDataReader.loadTestData();

        Assert.assertNotNull(data);
        Assert.assertNotNull(data.getPosts());
        Assert.assertEquals(
                data.getPosts().getCreatePost().getTitle(),
                "SDET Preparation"
        );
    }

    @Test
    public void postLifecycleWorkflow() {
        TestDataPOJO testData = TestDataReader.loadTestData();
        PostPOJO post = testData.getPosts().getCreatePost();
        Response postResponse = ApiClient.post("/posts", post, false);
        Assert.assertEquals(postResponse.getStatusCode(), 201);
        Assert.assertEquals(postResponse.jsonPath().getString("title"), post.getTitle());

        Response getResponse = ApiClient.get("/posts/1", false);
        Assert.assertEquals(getResponse.getStatusCode(), 200);
        Assert.assertEquals(getResponse.jsonPath().getInt("id"), 1);

        PostPOJO update = testData.getPosts().getUpdatePost();
        Response updateResponse = ApiClient.put("/posts/1", update, false);
        Assert.assertEquals(updateResponse.getStatusCode(), 200);
        Assert.assertEquals(updateResponse.jsonPath().getString("title"), "Updated SDET Preparation");
        Assert.assertEquals(updateResponse.jsonPath().getString("body"), "Learning API automation with reusable frameworks");

        PostPOJO patch = testData.getPosts().getPatchPost();
        Response patchResponse = ApiClient.patch("/posts/1", patch, false);
        Assert.assertEquals(patchResponse.getStatusCode(), 200);
        Assert.assertEquals(patchResponse.jsonPath().getString("body"), "Updated body using PATCH");
    }

    @Test
    public void getPost() {
        Response response = ApiClient.get("/posts/1", false);
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("id"), 1);
        Assert.assertEquals(response.jsonPath().getInt("userId"), 1);
    }

    @Test
    public void deletePost() {
        Response response = ApiClient.delete("/posts/1", false);
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void getUser() {
        given()
            .spec(ApiSpecifications.requestSpec())
        .when()
            .get("/users/1")
        .then()
            .spec(ApiSpecifications.responseSpec())
            .body("id", equalTo(1))
            .body("username", equalTo("Bret"));
    }

    //Serialization test
    @Test
    public void postPost() {
        TestDataPOJO testData = TestDataReader.loadTestData();
        PostPOJO post = testData.getPosts().getCreatePost();
        Response response = ApiClient.post("/posts", post, false);
        Assert.assertEquals(response.getStatusCode(), 201);
        Assert.assertEquals(response.jsonPath().getInt("userId"), 1);
        Assert.assertEquals(response.jsonPath().getString("title"), "SDET Preparation");
        Assert.assertEquals(response.jsonPath().getString("body"), "Learning API automation using REST Assured");
    }

    @Test
    public void patchPost() {
        TestDataPOJO testData = TestDataReader.loadTestData();
        PostPOJO patch = testData.getPosts().getPatchPost();
        Response response = ApiClient.patch("/posts/1", patch, false);
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("userId"), 1);
        Assert.assertEquals(response.jsonPath().getString("title"), "sunt aut facere repellat provident occaecati excepturi optio reprehenderit");
        Assert.assertEquals(response.jsonPath().getString("body"), "Updated body using PATCH");
    }

    @Test
    public void putPost() {
        TestDataPOJO testData = TestDataReader.loadTestData();
        PostPOJO update = testData.getPosts().getUpdatePost();
        Response response = ApiClient.put("/posts/1", update, false);
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("userId"), 1);
        Assert.assertEquals(response.jsonPath().getString("title"), "Updated SDET Preparation");
        Assert.assertEquals(response.jsonPath().getString("body"), "Learning API automation with reusable frameworks");
    }

    //De-Serialization test
    @Test
    public void getPostPOJO() {
        PostPOJO response = given()
                .spec(ApiSpecifications.requestSpec())
                .when()
                    .get("/posts/1")
                    .as(PostPOJO.class);

        Assert.assertEquals(response.getId(), 1);
        Assert.assertEquals(response.getUserId(), 1);
        Assert.assertFalse(response.getTitle().isEmpty());
    }

    //Data Provider test
    @Test(dataProvider = "postIds")
    public void getMultiplePosts(int postId) {
        given()
            .spec(ApiSpecifications.requestSpec())
            .pathParam("postId", postId)
        .when()
            .get("/posts/{postId}")
        .then()
            .spec(ApiSpecifications.responseSpec())
            .body("id", equalTo(postId));
    }
}