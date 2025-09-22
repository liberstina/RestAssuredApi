import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class PostTests {
    @BeforeTest
    public void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com/";
    }

    @Test
    public void testGetPostById() {
        int postId = 1;
        Response response = RestAssured
                .given()
                .when()
                .get("/posts/" + postId);
        System.out.println("Post Title: " + response.jsonPath().getString("title"));
        assertEquals(response.getStatusCode(), 200);
        assertEquals(response.jsonPath().getInt("id"), postId);
    }

    @Test
    public void testCreatePost() {
        String requestBody = """
            {
              "title": "webinar post",
              "body": "hello world from RestAssured",
              "userId": 1
            }
        """;

        Response response = RestAssured
                .given()
                .header("Content-type", "application/json")
                .and()
                .body(requestBody)
                .when()
                .post("/posts");

        System.out.println(response.asPrettyString());

        assertEquals(response.getStatusCode(), 201);
        assertEquals(response.jsonPath().getString("title"), "webinar post");
        assertEquals(response.jsonPath().getString("body"), "hello world from RestAssured");
        assertEquals(response.jsonPath().getInt("userId"), 1);
    }
}
