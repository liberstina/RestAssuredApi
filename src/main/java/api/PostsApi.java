package api;

import api.model.PostResponse;
import api.model.PostRequest;
import config.Endpoints;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class PostsApi extends Api{
    public PostsApi(RequestSpecification requestSpecification) {
        super(requestSpecification);
    }

    public PostResponse getPost(int id){
        return requestSpecification
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .pathParam("id", id)
                .log().all()
                .when()
                .get(Endpoints.POSTS.getValue() + "/{id}")
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .extract().as(PostResponse.class);
    }

    public PostResponse createPost(PostRequest body){
        return requestSpecification
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(body)
                .log().all()
                .when()
                .post(Endpoints.POSTS.getValue())
                .then()
                .log().all()
                .assertThat()
                .statusCode(201)
                .extract()
                .response().as(PostResponse.class);
    }
}
