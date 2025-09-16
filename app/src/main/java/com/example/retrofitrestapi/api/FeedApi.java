package com.example.retrofitrestapi.api;

import com.example.retrofitrestapi.model.Feeds;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface FeedApi {

    // Salvar o Feed
    @POST("posts")
    Call<Feeds> salvarFeed(@Body Feeds feeds);
}
