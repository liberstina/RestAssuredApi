package config;

import java.net.URI;

public class Settings {
    public static String getBaseUrl(){
        return URI.create("https://jsonplaceholder.typicode.com/").toString();
    }
}

