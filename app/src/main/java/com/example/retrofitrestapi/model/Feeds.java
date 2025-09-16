package com.example.retrofitrestapi.model;

public class Feeds {

    private String id;
    private String title;
    private String body;
    private String userId;

    public Feeds() {}

    public Feeds(String id, String title, String userId, String body) {
        this.id = id;
        this.title = title;
        this.userId = userId;
        this.body = body;
    }


    // Getters e Setters

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    @Override
    public String toString() {
        return "Feeds [id=" + id + ", title=" + title + ", body=" + body + ", userId=" + userId + "]";
    }
}
