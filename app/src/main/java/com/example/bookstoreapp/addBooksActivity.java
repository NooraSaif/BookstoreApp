package com.example.bookstoreapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class addBooksActivity extends AppCompatActivity {
    EditText bookT, author, isbn, de;
    Button btnAdd;
    DatabaseReference dbRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_books);

        bookT = findViewById(R.id.bookTitle);
        author = findViewById(R.id.Author);
        isbn = findViewById(R.id.isbn);
        de = findViewById(R.id.dec);
        btnAdd = findViewById(R.id.btnAdd);

        dbRef = FirebaseDatabase.getInstance().getReference("Books");

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addStudent();
            }
        });
    }

    private void addStudent()
    {
        String n = bookT.getText().toString();
        String s = author.getText().toString();
        String c = isbn.getText().toString();
        String m = de.getText().toString();

        if (n.isEmpty() || s.isEmpty() || c.isEmpty() || m.isEmpty()) {
            Toast.makeText(this, "Please enter all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        String id = dbRef.push().getKey();
        Books student = new Books(id, n, s, c, m);

        dbRef.child(id).setValue(student);
        Toast.makeText(this, "Books Added", Toast.LENGTH_SHORT).show();
        finish();
    }

}