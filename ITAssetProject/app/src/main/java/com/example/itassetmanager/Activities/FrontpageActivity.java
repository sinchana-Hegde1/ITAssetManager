package com.example.itassetmanager.Activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.itassetmanager.R;

public class FrontpageActivity extends AppCompatActivity {

    private Button btnAdmin, btnUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_front_page);

        btnAdmin = findViewById(R.id.btnAdmin);
        btnUser = findViewById(R.id.btnUser);

        btnAdmin.setOnClickListener(v -> {
            Intent intent = new Intent(FrontpageActivity.this, LoginActivity.class);
            intent.putExtra("role", "admin");
            startActivity(intent);
        });

        btnUser.setOnClickListener(v -> {
            Intent intent = new Intent(FrontpageActivity.this, LoginActivity.class);
            intent.putExtra("role", "user");
            startActivity(intent);
        });
    }
}
