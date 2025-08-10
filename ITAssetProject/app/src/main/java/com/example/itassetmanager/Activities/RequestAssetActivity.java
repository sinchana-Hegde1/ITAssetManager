package com.example.itassetmanager.Activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.itassetmanager.Database.DataBaseHelper;
import com.example.itassetmanager.R;

public class RequestAssetActivity extends AppCompatActivity {

    private EditText editAssetName, editAssetType, editReason;
    private Button btnSubmit;
    private DataBaseHelper db;
    private String email, role;
    private static final String TAG = "RequestAsset";

    @Override
    protected void onCreate(Bundle s) {
        super.onCreate(s);
        setContentView(R.layout.activity_request_asset);

        editAssetName = findViewById(R.id.editAssetName);
        editAssetType = findViewById(R.id.editAssetType);
        editReason = findViewById(R.id.editReason);
        btnSubmit = findViewById(R.id.btnSubmitRequest);

        db = new DataBaseHelper(this);
        email = getIntent().getStringExtra("email");
        role = getIntent().getStringExtra("role");

        if (email == null || role == null) {
            Toast.makeText(this, "User data missing", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        btnSubmit.setOnClickListener(v -> {
            String asset = editAssetName.getText().toString().trim();
            String type = editAssetType.getText().toString().trim();
            String reason = editReason.getText().toString().trim();

            if (asset.isEmpty() || type.isEmpty() || reason.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            Log.d(TAG, "Submitting Request:\nAsset: " + asset + "\nType: " + type + "\nReason: " + reason + "\nBy: " + email);

            boolean success = db.insertRequest(asset, type, reason, email);

            if (success) {
                Toast.makeText(this, "Request successfully submitted!", Toast.LENGTH_SHORT).show();
                Intent dashboardIntent = role.equalsIgnoreCase("admin")
                        ? new Intent(this, AdminDashboardActivity.class)
                        : new Intent(this, UserDashboardActivity.class);
                dashboardIntent.putExtra("email", email);
                dashboardIntent.putExtra("role", role);
                startActivity(dashboardIntent);
                finish();
            } else {
                Toast.makeText(this, "Error: Could not submit request. Please try again.", Toast.LENGTH_LONG).show();
                Log.e(TAG, "Failed to insert request in DB.");
            }
        });

    }
}
