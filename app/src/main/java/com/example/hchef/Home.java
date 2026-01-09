package com.example.hchef;

import android.content.Intent;
import android.os.Bundle;
import android.widget.GridView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Home extends AppCompatActivity {

    GridView gridView;

    String[] items = {
            "Pizza", "Burger", "Pasta", "Soup","Ice Cream", "Chocolate Cake",
             "GrilledChicken","Karahi"
    };

    int[] icons = {
            R.drawable.piza,
            R.drawable.burg,
            R.drawable.past,
            R.drawable.so,
            R.drawable.ii,
            R.drawable.cak,
            R.drawable.gg,
            R.drawable.download
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        gridView = findViewById(R.id.gridView);

        MyAdapter adapter = new MyAdapter(this, items, icons);
        gridView.setAdapter(adapter);

        gridView.setOnItemClickListener((parent, v, pos, id) -> {
            Toast.makeText(this, "Selected: " + items[pos], Toast.LENGTH_SHORT).show();
            Intent i = new Intent(Home.this, ModeActivity.class);
            i.putExtra("mode", items[pos]);
            startActivity(i);
        });
    }
}
