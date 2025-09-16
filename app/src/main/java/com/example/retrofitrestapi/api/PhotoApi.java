package com.example.retrofitrestapi.api;

import com.example.retrofitrestapi.model.Photo;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface PhotoApi {

    // Definir o EndPoint
    @GET("/v2/list?limit=10")
    Call<List<Photo>> getAllPhotos();

    // Definir parametro para limitar a quantidade de fotos
    @GET("/v2/list")
    Call<List<Photo>> getPhotosByLimit(@Query("limit") int limite);
}
