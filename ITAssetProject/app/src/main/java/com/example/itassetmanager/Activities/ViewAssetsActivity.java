package com.example.itassetmanager.Activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.itassetmanager.Database.DataBaseHelper;
import com.example.itassetmanager.R;

import java.util.ArrayList;

public class ViewAssetsActivity extends AppCompatActivity {

    private ListView assetsListView;
    private DataBaseHelper dbHelper;
    private ArrayList<String> assetList;
    private String email, role;
    private Button btnBackToDashboard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_assets);

        try {
            email = getIntent().getStringExtra("email");
            role = getIntent().getStringExtra("role");

            if (email == null || role == null) {
                Toast.makeText(this, "Missing user info", Toast.LENGTH_SHORT).show();
                finish();
                return;
            }

            Log.d("ViewAssets", "User: " + email + " Role: " + role);

            assetsListView = findViewById(R.id.assetsListView);
            btnBackToDashboard = findViewById(R.id.btnBackToDashboard);
            dbHelper = new DataBaseHelper(this);
            assetList = dbHelper.getAllAssets();

            if (assetList == null || assetList.isEmpty()) {
                Toast.makeText(this, "No assets found", Toast.LENGTH_LONG).show();
            } else {
                ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                        android.R.layout.simple_list_item_1, assetList);
                assetsListView.setAdapter(adapter);
            }

            btnBackToDashboard.setOnClickListener(v -> {
                Intent intent;
                if ("admin".equalsIgnoreCase(role)) {
                    intent = new Intent(this, AdminDashboardActivity.class);
                } else {
                    intent = new Intent(this, UserDashboardActivity.class);
                }
                intent.putExtra("email", email);
                intent.putExtra("role", role);
                startActivity(intent);
                finish();
            });


        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
            Log.e("ViewAssetsError", "Exception", e);
            finish();
        }
    }
}
