package setup;

import api.PostsApi;
import config.Settings;
import io.restassured.RestAssured;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class ApiTest {
    private RequestSpecification requestSpecification;

    public ApiTest(RequestSpecification config){ this.requestSpecification = config;}


    public static ApiTest api() {
        RestAssuredConfig config = RestAssured.config()
                .httpClient(HttpClientConfig.httpClientConfig()
                        .setParam("http.connection.timeout", 180000)
                        .setParam("http.socket.timeout", 180000));

        return new ApiTest(given().config(config));
    }

    public PostsApi postsApi(){
        return new PostsApi(requestSpecification.baseUri(Settings.getBaseUrl()));
    }
}
