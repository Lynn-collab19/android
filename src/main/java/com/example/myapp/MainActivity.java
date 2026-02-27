package com.example.myapp;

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

public class MainActivity extends AppCompatActivity {

    private EditText password;
    private EditText phone_number;
    private Button button;
    private TextView Result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        password = findViewById(R.id.editTextNumberPassword);

        phone_number = findViewById(R.id.editTextPhone);

        button = findViewById(R.id.button);

        Result = findViewById(R.id.edResult);

        button.setOnClickListener(v -> {

            String phone = phone_number.getText().toString();

            String password_ = password.getText().toString();

            Result.setText("Hello Lyn!! " + "your phone number"+ phone + "and your password is " + password_);


        });


//
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//
//        });
    }









}