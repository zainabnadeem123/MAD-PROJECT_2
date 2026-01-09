package com.example.hchef;



import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class saveinfo extends AppCompatActivity {

    TextView tvResult;
    Button btnBack;
    Button btnNext;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saveinfo);

        tvResult = findViewById(R.id.tvResult);
        btnBack = findViewById(R.id.btnBack);
        btnNext = findViewById(R.id.btnNext);


        String name = getIntent().getStringExtra("username");
        int age = getIntent().getIntExtra("age", 0);


        tvResult.setText("Username: " + name + "\nAge: " + age);


        Toast.makeText(saveinfo.this, "Info safe  Successfully", Toast.LENGTH_SHORT).show();


        btnBack.setOnClickListener(v -> finish());
        btnNext.setOnClickListener(v -> {
            Intent intent = new Intent(saveinfo.this, last_screen.class);
            intent.putExtra("username", name);
            intent.putExtra("age", age);
            startActivity(intent);
        });
    }
}