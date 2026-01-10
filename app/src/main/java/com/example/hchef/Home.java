package com.example.hchef;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.GridView;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.firebase.auth.FirebaseAuth;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.LoadAdError;
import androidx.annotation.NonNull;

public class Home extends AppCompatActivity {

    GridView gridView;
    DrawerLayout drawerLayout;
    Toolbar toolbar;
    private InterstitialAd mInterstitialAd; // Variable for Ad

    String[] items = {"Pizza", "Burger", "Pasta", "Soup", "Ice Cream", "Chocolate Cake", "GrilledChicken", "Karahi"};
    int[] icons = {R.drawable.pizza2, R.drawable.burger2, R.drawable.pasta, R.drawable.soup2, R.drawable.icecream2, R.drawable.cake2, R.drawable.grillchicken2, R.drawable.karahi2};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Initialize Ads
        MobileAds.initialize(this, initializationStatus -> {});
        loadInterstitialAd();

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

        findViewById(R.id.btnHome).setOnClickListener(v -> drawerLayout.closeDrawer(GravityCompat.START));

        findViewById(R.id.btnMode).setOnClickListener(v -> {
            startActivity(new Intent(Home.this, ModeActivity.class));
            drawerLayout.closeDrawer(GravityCompat.START);
        });

        findViewById(R.id.btnFragment).setOnClickListener(v -> {
            startActivity(new Intent(Home.this, saveinfo.class));
            drawerLayout.closeDrawer(GravityCompat.START);
        });

        findViewById(R.id.btnOpenQR).setOnClickListener(v -> {
            startActivity(new Intent(Home.this, scan.class));
            drawerLayout.closeDrawer(GravityCompat.START);
        });

        findViewById(R.id.btnchatbot).setOnClickListener(v -> {
            startActivity(new Intent(Home.this, ChatBot.class));
            drawerLayout.closeDrawer(GravityCompat.START);
        });

        // AD BUTTON LISTENER
        findViewById(R.id.btnAdd).setOnClickListener(v -> {
            if (mInterstitialAd != null) {
                mInterstitialAd.show(Home.this);
                loadInterstitialAd(); // Reload for next time
            } else {
                Log.d("TAG", "The interstitial ad wasn't ready yet.");
            }
            drawerLayout.closeDrawer(GravityCompat.START);
        });

        findViewById(R.id.btnlogout).setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            startActivity(new Intent(Home.this, login.class));
            finish();
        });
    }

    // Helper method to load the ad
    private void loadInterstitialAd() {
        AdRequest adRequest = new AdRequest.Builder().build();
        // Use "ca-app-pub-3940256099942544/1033173712" for testing
        InterstitialAd.load(this,"ca-app-pub-3940256099942544/1033173712", adRequest,
                new InterstitialAdLoadCallback() {
                    @Override
                    public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
                        mInterstitialAd = interstitialAd;
                    }

                    @Override
                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                        mInterstitialAd = null;
                    }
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