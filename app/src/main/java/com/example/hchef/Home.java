package com.example.hchef;

import android.content.Intent;
import android.os.Bundle;
import android.widget.GridView;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.firebase.auth.FirebaseAuth;

public class Home extends AppCompatActivity {

    GridView gridView;
    DrawerLayout drawerLayout;
    Toolbar toolbar;

    String[] items = {"Pizza", "Burger", "Pasta", "Soup", "Ice Cream", "Chocolate Cake", "GrilledChicken", "Karahi"};
    int[] icons = {R.drawable.pizza2, R.drawable.burger2, R.drawable.pasta, R.drawable.soup2, R.drawable.icecream2, R.drawable.cake2, R.drawable.grillchicken2, R.drawable.karahi2};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        gridView = findViewById(R.id.gridView);
        drawerLayout = findViewById(R.id.drawerLayout);
        toolbar = findViewById(R.id.toolbar);

        MyAdapter adapter = new MyAdapter(this, items, icons);
        gridView.setAdapter(adapter);
        gridView.setOnItemClickListener((parent, v, pos, id) -> {
            Intent i = new Intent(Home.this, ModeActivity.class);
            i.putExtra("mode", items[pos]);
            startActivity(i);
        });

        setSupportActionBar(toolbar);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar, 0, 0);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // --- BUTTON LISTENERS ---

        // Home Navigation
        findViewById(R.id.btnHome).setOnClickListener(v -> {
            drawerLayout.closeDrawer(GravityCompat.START);
        });

        // Mode Navigation
        findViewById(R.id.btnMode).setOnClickListener(v -> {
            startActivity(new Intent(Home.this, ModeActivity.class));
            drawerLayout.closeDrawer(GravityCompat.START);
        });

        // Details Navigation
        findViewById(R.id.btnFragment).setOnClickListener(v -> {
            startActivity(new Intent(Home.this, saveinfo.class));
            drawerLayout.closeDrawer(GravityCompat.START);
        });

        // QR Scan Navigation
        findViewById(R.id.btnOpenQR).setOnClickListener(v -> {
            startActivity(new Intent(Home.this, scan.class));
            drawerLayout.closeDrawer(GravityCompat.START);
        });

        // HomeChef AI Chatbot Navigation
        findViewById(R.id.btnchatbot).setOnClickListener(v -> {
            startActivity(new Intent(Home.this, ChatBot.class)); // Navigates to your chatbot activity
            drawerLayout.closeDrawer(GravityCompat.START);
        });

        // Logout
        findViewById(R.id.btnlogout).setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            startActivity(new Intent(Home.this, login.class));
            finish();
        });
    }

    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }
}