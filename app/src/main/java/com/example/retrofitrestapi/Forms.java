package com.example.retrofitrestapi;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.retrofitrestapi.api.FeedApi;
import com.example.retrofitrestapi.model.Feeds;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class Forms extends AppCompatActivity {

    private Retrofit retrofit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_forms);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ((Button) findViewById(R.id.btnEviaPost)).setOnClickListener(v -> {
            
            // Chamar a API
            chamarApiPost();
        });
    }

    private void chamarApiPost() {

        // Criar a chamada do EndPoint
        String url = "https://jsonplaceholder.typicode.com/posts";

        retrofit = new Retrofit.Builder()
                .baseUrl(url)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        // Montar Objeto
        Feeds objFeed = new Feeds(
                ((EditText) findViewById(R.id.inpId)).getText().toString(),
                ((EditText) findViewById(R.id.inpUserId)).getText().toString(),
                ((EditText) findViewById(R.id.inpBody)).getText().toString(),
                ((EditText) findViewById(R.id.inpTitle)).getText().toString()

        );

        // Chamar o EndPoint
        FeedApi feedApi = retrofit.create(FeedApi.class);
        Call<Feeds> call = feedApi.salvarFeed(objFeed);

        call.enqueue(new Callback<Feeds>() {

            @Override
            public void onResponse(Call<Feeds> call, Response<Feeds> response) {
                if(response.isSuccessful()) {
                    ((TextView) findViewById(R.id.txtOut)).setVisibility(View.VISIBLE);
                    ((TextView) findViewById(R.id.txtOut)).setText("Status" + response.code() + "\n" + "Body: " + response.body().toString());
                }
            }


            @Override
            public void onFailure(Call<Feeds> call, Throwable t) {

            }
        });
    }
}