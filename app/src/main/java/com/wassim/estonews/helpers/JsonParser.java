package com.wassim.estonews.helpers;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.wassim.estonews.models.Article;

import java.lang.reflect.Type;
import java.util.List;

public class JsonParser {

    public static List<Article> parseArticles(String json) {
        Gson gson = new Gson();
        Type type = new TypeToken<List<Article>>(){}.getType();
        return gson.fromJson(json, type);
    }
}