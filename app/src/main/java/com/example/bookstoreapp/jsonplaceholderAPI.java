package com.example.bookstoreapp;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface jsonplaceholderAPI {
    @GET("comment")
    Call<List<comments>>getPost();


}
