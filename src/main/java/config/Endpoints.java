package config;

public enum Endpoints {
    //POSTS
    POSTS("posts");

    private String value;

    Endpoints(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
