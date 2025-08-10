package com.example.itassetmanager.Activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import com.example.itassetmanager.R;

public class UserDashboardActivity extends AppCompatActivity {

    Button btnViewAssets, btnRequestAsset, btnViewRequests , btnTransferAsset;
    ;
    String userEmail, userRole;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_dashboard);

        userEmail = getIntent().getStringExtra("email");
        userRole = getIntent().getStringExtra("role");

        if (userEmail == null || userRole == null) {
            Toast.makeText(this, "User info missing", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        Log.d("UserDashboard", "User: " + userEmail + " Role: " + userRole);

        btnViewAssets = findViewById(R.id.btnViewAssets);
        btnRequestAsset = findViewById(R.id.btnRequestAsset);
        btnViewRequests = findViewById(R.id.btnViewRequests);
        btnTransferAsset = findViewById(R.id.btnTransferAsset);


        btnViewAssets.setOnClickListener(v -> {
            Intent intent = new Intent(this, ViewAssetsActivity.class);
            intent.putExtra("email", userEmail);
            intent.putExtra("role", userRole);
            startActivity(intent);
        });

        btnRequestAsset.setOnClickListener(v -> {
            Intent intent = new Intent(this, RequestAssetActivity.class);
            intent.putExtra("email", userEmail);
            intent.putExtra("role", userRole);
            startActivity(intent);
        });

        btnViewRequests.setOnClickListener(v -> {
            Intent intent = new Intent(this, ViewRequestsActivity.class);
            intent.putExtra("email", userEmail);
            intent.putExtra("role", userRole);
            startActivity(intent);
        });
        btnTransferAsset.setOnClickListener(v -> {
            Intent intent = new Intent(this, TransferAssetActivity.class);
            intent.putExtra("email", userEmail);
            intent.putExtra("role", userRole);
            startActivity(intent);
        });


        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                finish(); // only close current, not full app
            }
        });
    }
}
