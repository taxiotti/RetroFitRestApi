package com.example.retrofitrestapi;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.retrofitrestapi.adapter.PhotoAdapter;
import com.example.retrofitrestapi.api.PhotoApi;
import com.example.retrofitrestapi.model.Photo;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class GetPhotos extends AppCompatActivity {

    Retrofit retrofit;
    private RecyclerView photoRecyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_get_photos);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Depois vamos carregar o Recycler View
        photoRecyclerView = findViewById(R.id.foto_rv);
        photoRecyclerView.setLayoutManager(new LinearLayoutManager(this));


        // Chamar a API

        chamarApiGetAllPhotos();
    }

    private void chamarApiGetAllPhotos() {

        // Definir a URL da API
        // https://picsum.photos/v2/list?limit=10

        String url = "https://picsum.photos";

        // Configurar o Retrofit
        retrofit = new Retrofit.Builder()
                .baseUrl(url)

                // A Url tem que sempre ser em formato de Gson
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        // Criar a chamada do EndPoint
        PhotoApi photoApi = retrofit.create(PhotoApi.class);
        Call<List<Photo>> call = photoApi.getAllPhotos();
        // Call<List<Photo>> call = photoApi.getPhotosByLimit(2);

        // Executar a chamada
        call.enqueue(new Callback<List<Photo>>() {
            @Override
            public void onResponse(Call<List<Photo>> call, Response<List<Photo>> response) {
                List<Photo> photos = response.body();
                photoRecyclerView.setAdapter(new PhotoAdapter(photos));

                // Carregar o Recycler View
                System.out.println("Funcionou");
            }

            @Override
            public void onFailure(Call<List<Photo>> call, Throwable t) {

            }
        });
    }
}