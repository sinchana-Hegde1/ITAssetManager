package com.example.itassetmanager.Activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import com.example.itassetmanager.R;

public class AdminDashboardActivity extends AppCompatActivity {

    Button btnAddAsset, btnDeleteAsset, btnAssignAsset, btnTransferAsset, btnViewRequests, btnViewAssetsAdmin;
    String adminEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        // ✅ Retrieve email passed from LoginActivity
        adminEmail = getIntent().getStringExtra("email");
        if (adminEmail == null || adminEmail.isEmpty()) {
            Toast.makeText(this, "Admin email not received", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // ✅ Initialize buttons
        btnAddAsset = findViewById(R.id.btnAddAsset);
        btnDeleteAsset = findViewById(R.id.btnDeleteAsset);
        btnAssignAsset = findViewById(R.id.btnAssignAsset);
        btnTransferAsset = findViewById(R.id.btnTransferAsset);
        btnViewRequests = findViewById(R.id.btnViewRequests);
        btnViewAssetsAdmin = findViewById(R.id.btnViewAssetsAdmin); // Newly added button

        // ✅ Set click listeners
        btnAddAsset.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddAssetActivity.class);
            intent.putExtra("email", adminEmail);
            intent.putExtra("role", "admin");
            startActivity(intent);
        });

        btnDeleteAsset.setOnClickListener(v -> {
            Intent intent = new Intent(this, DeleteAssetActivity.class);
            intent.putExtra("email", adminEmail);
            intent.putExtra("role", "admin");
            startActivity(intent);
        });

        btnAssignAsset.setOnClickListener(v -> {
            Intent intent = new Intent(this, AssignAssetActivity.class);
            intent.putExtra("email", adminEmail);
            intent.putExtra("role", "admin");
            startActivity(intent);
        });

        btnTransferAsset.setOnClickListener(v -> {
            Intent intent = new Intent(this, TransferAssetActivity.class);
            intent.putExtra("email", adminEmail);
            intent.putExtra("role", "admin");
            startActivity(intent);
        });

        btnViewRequests.setOnClickListener(v -> {
            Intent intent = new Intent(this, ViewRequestsActivity.class);
            intent.putExtra("email", adminEmail);
            intent.putExtra("role", "admin");
            startActivity(intent);
        });

        btnViewAssetsAdmin.setOnClickListener(v -> {
            Intent intent = new Intent(this, ViewAssetsActivity.class);
            intent.putExtra("email", adminEmail);
            intent.putExtra("role", "admin");
            startActivity(intent);
        });

        // ✅ Prevent back navigation to LoginActivity
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                finishAffinity(); // Exits app when back pressed
            }
        });
    }
}
