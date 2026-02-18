package itaca.play.platform;

import itaca.play.content.Content;

import java.time.LocalDateTime;

public class User {
    public String name;
    public String email;
    public LocalDateTime created_at;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
        this.created_at = LocalDateTime.now();
    }

    public void watch(Content content){
        System.out.println(name + " ist watching: ");
        content.reproduce();
    }
}
