package com.example.hchef;



import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class from_one_to_another extends AppCompatActivity {

    EditText etName;
    DatePicker datePicker;
    Button btnSend;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_from_one_to_another);

        etName = findViewById(R.id.etName);
        datePicker = findViewById(R.id.datePicker);
        btnSend = findViewById(R.id.btnSend);

        btnSend.setOnClickListener(v -> {

            String name = etName.getText().toString();
            int year = datePicker.getYear();
            int currentYear = 2025;
            int age = currentYear - year;

            // Send data to userInfo screen
            Intent i = new Intent(from_one_to_another.this, saveinfo.class);
            i.putExtra("username", name);
            i.putExtra("age", age);
            startActivity(i);
        });
    }
}