package com.wassim.estonews.models;

public class Article {

    private int id;
    private String title;
    private String body;

    // EMPTY constructor required for Gson
    public Article() {
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getBody() {
        return body;
    }

    public String getImageUrl() {
        return "https://picsum.photos/seed/" + id + "/300/300";
    }
}