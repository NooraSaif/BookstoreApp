package com.example.bookstoreapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class updateBooksActivity extends AppCompatActivity {

    EditText bt, a, isbn, des;
    Button btnUpdate, btnDelete;
    DatabaseReference dbRef;
    String id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_books);

        bt = findViewById(R.id.bt);
        a = findViewById(R.id.a);
        isbn = findViewById(R.id.isbn);
        des = findViewById(R.id.d);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        id = getIntent().getStringExtra("id");
        bt.setText(getIntent().getStringExtra("BookTitle"));
        a.setText(getIntent().getStringExtra("Author"));
        isbn.setText(getIntent().getStringExtra("ISBN"));
        des.setText(getIntent().getStringExtra("Description"));

        dbRef = FirebaseDatabase.getInstance().getReference("Books").child(id);

        btnUpdate.setOnClickListener(view -> updateStudent());

        btnDelete.setOnClickListener(view -> deleteStudent());
    }

    private void updateStudent() {
        Books s = new Books(
                id,
                bt.getText().toString(),
                a.getText().toString(),
                isbn.getText().toString(),
                des.getText().toString()
        );

        dbRef.setValue(s).addOnSuccessListener(unused ->
                Toast.makeText(this, "Updated Successfully", Toast.LENGTH_SHORT).show());

        finish();
    }

    private void deleteStudent() {
        dbRef.removeValue()
                .addOnSuccessListener(unused ->
                        Toast.makeText(this, "Deleted Successfully", Toast.LENGTH_SHORT).show());

        finish();
    }
}