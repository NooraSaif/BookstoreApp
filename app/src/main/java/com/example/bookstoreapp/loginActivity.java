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

public class loginActivity extends AppCompatActivity {
    private EditText LoginEmail, LoginPassword;
    private Button LoginButton;
    private ProgressBar SPB;
    private FirebaseAuth auth;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        auth = FirebaseAuth.getInstance();

        // initialising all views through id defined above
        LoginEmail = findViewById(R.id.LoginEmail);
        LoginPassword = findViewById(R.id.LoginPassword);
        LoginButton = findViewById(R.id.LoginBtn);
        SPB = findViewById(R.id.LProgressBar);

        LoginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                loginUserAccount();
            }
        });

    }

    private void loginUserAccount()
    {
        // show the visibility of progress bar to show loading
        SPB.setVisibility(View.VISIBLE);

        // Take the value of two edit texts in Strings
        String email, password;
        email = LoginEmail.getText().toString();
        password = LoginPassword.getText().toString();

        // validations for input email and password
        if (TextUtils.isEmpty(email)) {
            Toast.makeText(getApplicationContext(),"Cannot be empty!",Toast.LENGTH_LONG).show();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            Toast.makeText(getApplicationContext(),"Cannot be empty!",Toast.LENGTH_LONG).show();
            return;
        }

        auth.signInWithEmailAndPassword(email,password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
            @Override
            public void onComplete(@NonNull Task<AuthResult> task) {
                if (task.isSuccessful()) {
                    Toast.makeText(getApplicationContext(),"Login successful!!",Toast.LENGTH_LONG).show();

                    // hide the progress bar
                    SPB.setVisibility(View.GONE);

                    // if sign-in is successful
                    // intent to home activity
                    Intent intent = new Intent(loginActivity.this, MainActivity.class);
                    startActivity(intent);
                } else {

                    // sign-in failed
                    Toast.makeText(getApplicationContext(),"Login failed!!",Toast.LENGTH_LONG).show();

                    // hide the progress bar
                    SPB.setVisibility(View.GONE);
                }
            }
        });

    }
}