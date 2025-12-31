package com.example.bookstoreapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class commentActivity extends AppCompatActivity {
    TextView display;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display=(TextView) findViewById(R.id.views);

        Retrofit rt=new Retrofit.Builder()
                .baseUrl("https://jsonplaceholder.typicode.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        jsonplaceholderAPI jpa=rt.create(jsonplaceholderAPI.class);
        Call<List<comments>>call=jpa.getPost();
        call.enqueue(new Callback<List<comments>>() {
            @Override
            public void onResponse(Call<List<comments>> call, Response<List<comments>> response) {
                if (!response.isSuccessful()){
                    display.setText("Code"+response.code());
                    return;
                }

                List<comments>posts=response.body();
                for(comments comment:posts){
                    String d="";
                    d+="ID:"+comment.getId() +"\n";
                    d+="Post Id"+comment.getPostId() +"\n";
                    d+="Name"+comment.getName() +"\n";
                    d+="Email"+comment.getEmail() +"\n";
                    d+="Body"+comment.getBody() +"\n";
                    display.append(d);
                }
            }

            @Override
            public void onFailure(Call<List<comments>> call, Throwable c) {
                display.setText(c.getMessage());

            }
        });
    }
}