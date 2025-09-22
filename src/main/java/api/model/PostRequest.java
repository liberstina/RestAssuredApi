package api.model;
import lombok.Builder;
import lombok.Data;

@Data
@Builder(toBuilder = true)
public class PostRequest {
    @Builder.Default
    private String title = "webinar post";

    @Builder.Default
    private String body = "hello world from RestAssured";

    @Builder.Default
    private int userId = 1;
}