package com.example.bookstoreapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private TextView tv;
    private Button update, btnAdd, btnView, commentBtn;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tv = findViewById(R.id.mrp);
        tv.setText("Admin Dashboard: Managing Books");

        update = findViewById(R.id.update);
        btnAdd = findViewById(R.id.btnAdd);
        btnView = findViewById(R.id.btnView);
        commentBtn=findViewById(R.id.commentBtn);

        // Add Student
        btnAdd.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, addBooksActivity.class);
            startActivity(intent);
        });

        // View Students
        btnView.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, listBooksActivity.class);
            startActivity(intent);
        });

        update.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, updateBooksActivity.class);
            startActivity(intent);
        });

        commentBtn.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, commentActivity.class);
            startActivity(intent);
        });


    }
}