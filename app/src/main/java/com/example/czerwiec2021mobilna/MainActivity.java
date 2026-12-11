package com.example.czerwiec2021mobilna;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editEmail, editPassword, editRepeatPassword;
    Button btnSubmit;
    TextView txtWelcome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        editEmail = findViewById(R.id.editEmail);
        editPassword = findViewById(R.id.editPassword);
        editRepeatPassword = findViewById(R.id.editRepeatPassword);
        btnSubmit = findViewById(R.id.btnSubmit);
        txtWelcome = findViewById(R.id.txtWelcome);


        txtWelcome.setText("Jakub Milner");


        btnSubmit.setOnClickListener(v -> {

            String email = editEmail.getText().toString();
            String password = editPassword.getText().toString();
            String repeatPassword = editRepeatPassword.getText().toString();


            if (!email.contains("@")) {
                txtWelcome.setText("Nieprawidłowy adres e-mail");
            }


            else if (!password.equals(repeatPassword)) {
                txtWelcome.setText("Hasła się różnią");
            }


            else {
                txtWelcome.setText("Witaj " + email);
            }
        });
    }
}