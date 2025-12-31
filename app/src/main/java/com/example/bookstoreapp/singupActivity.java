package com.example.bookstoreapp;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class singupActivity extends AppCompatActivity {

    private EditText SingEmail, SingPassword;
    private Button SingButton;

    private Button LoginButton;
    private ProgressBar SPB;
    private FirebaseAuth auth;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_singup);

        auth = FirebaseAuth.getInstance();
        SingEmail = findViewById(R.id.SingEmail);
        SingPassword = findViewById(R.id.SingPassword);
        SingButton = findViewById(R.id.SingBtn);
        LoginButton = findViewById(R.id.LoginBtn2);
        SPB = findViewById(R.id.SProgressBar);

        SingButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                registerNewUser();
            }
        });
        LoginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(singupActivity.this, loginActivity.class);
                startActivity(intent);
            }
        });

    }

    private void registerNewUser()
    {
        SPB.setVisibility(View.VISIBLE);

        String email, password;
        email = SingEmail.getText().toString();
        password = SingPassword.getText().toString();

        if (TextUtils.isEmpty(email)) {
            Toast.makeText(getApplicationContext(),"Cannot be empty!",Toast.LENGTH_LONG).show();
            return;
        }
        if (TextUtils.isEmpty(password)) {
            Toast.makeText(getApplicationContext(),"Cannot be empty!",Toast.LENGTH_LONG).show();
            return;
        }

        auth.createUserWithEmailAndPassword(email,password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
            @Override
            public void onComplete(@NonNull Task<AuthResult> task) {
                if(task.isSuccessful())
                {
                    Toast.makeText(getApplicationContext(), "Successful Registered!", Toast.LENGTH_LONG).show();

                    SPB.setVisibility(View.GONE);

                    Intent intent = new Intent(singupActivity.this, loginActivity.class);
                    startActivity(intent);
                } else {

                    Toast.makeText(getApplicationContext(), "Sing Up failed!!" + " please Check your input", Toast.LENGTH_LONG).show();

                    SPB.setVisibility(View.GONE);

                }
            }
        });

    }
}