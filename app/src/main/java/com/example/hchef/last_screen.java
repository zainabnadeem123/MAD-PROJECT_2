package com.example.hchef;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.firebase.auth.FirebaseAuth;

public class last_screen extends AppCompatActivity {

    DrawerLayout drawerLayout;
    FirebaseAuth mAuth;
    Toolbar toolbar;
    Button btnHome, btnMode, btnFragment,btnlogout;
    Button btnOpenQR;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_last_screen);
        mAuth = FirebaseAuth.getInstance();
        drawerLayout = findViewById(R.id.drawerLayout);
        toolbar = findViewById(R.id.toolbar);
        btnHome = findViewById(R.id.btnHome);
        btnMode = findViewById(R.id.btnMode);
        btnFragment = findViewById(R.id.btnFragment);
        btnlogout=findViewById(R.id.btnlogout);
        btnOpenQR = findViewById(R.id.btnOpenQR);

        // Setup toolbar
        setSupportActionBar(toolbar);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                0,0
        );
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // Home button
        btnHome.setOnClickListener(v -> {
            Toast.makeText(this, "Home Clicked 🏠", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(last_screen.this, Home.class);
            startActivity(intent);
            drawerLayout.closeDrawer(GravityCompat.START);
        });

        // Mode button
        btnMode.setOnClickListener(v -> {
            Toast.makeText(this, "Mode Clicked ⚙️", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(last_screen.this, ModeActivity.class);
            startActivity(intent);
            drawerLayout.closeDrawer(GravityCompat.START);
        });

        // Fragment button
        btnFragment.setOnClickListener(v -> {
            Toast.makeText(this, "Fragment Clicked 🧩", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(last_screen.this, saveinfo.class);
            startActivity(intent);
            drawerLayout.closeDrawer(GravityCompat.START);
        });
        btnlogout.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            Intent intent = new Intent(last_screen.this, login.class);
            startActivity(intent);

        });
        btnOpenQR.setOnClickListener(v -> {
            Intent intent = new Intent(last_screen.this, scan.class);
            startActivity(intent);
            drawerLayout.closeDrawer(GravityCompat.START);
        });
    }

    // Close drawer on back pressed
    @Override
    public void onBackPressed() {
        if(drawerLayout.isDrawerOpen(GravityCompat.START)){
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }
}
