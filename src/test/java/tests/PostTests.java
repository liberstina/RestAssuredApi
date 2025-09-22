package tests;

import api.model.PostRequest;
import api.model.PostResponse;
import org.testng.Assert;
import org.testng.annotations.Test;
import setup.ApiTest;

public class PostTests {

    @Test
    public void getPostById() {
        int id = 1;
        PostResponse post1 = ApiTest.api().postsApi().getPost(id);
        Assert.assertEquals(post1.id, id);
        System.out.println("Post Title: " + post1.title);
    }

    @Test
    public void createNewPost(){
        String myNewTitle = "My new title";
        String myNewBody = "My new body";
        PostResponse newPost = ApiTest.api().postsApi().createPost(PostRequest.builder()
                .title(myNewTitle)
                .body(myNewBody).build());
        Assert.assertEquals(newPost.title, myNewTitle);
        Assert.assertEquals(newPost.userId, 1);
        Assert.assertEquals(newPost.body, myNewBody);

    }
}
