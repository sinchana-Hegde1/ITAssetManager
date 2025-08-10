package com.example.itassetmanager;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // No layout needed if this activity just forwards the user
        // Optional: You can add a splash screen layout if you want
        // setContentView(R.layout.activity_main);  // Uncomment if you have a splash UI

        // Start LoginActivity
        Intent intent = new Intent(MainActivity.this, com.example.itassetmanager.Activities.LoginActivity.class);
        startActivity(intent);
        finish(); // Prevent returning to MainActivity
    }
}
