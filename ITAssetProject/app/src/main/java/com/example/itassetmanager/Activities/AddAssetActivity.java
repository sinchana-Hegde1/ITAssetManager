package com.example.itassetmanager.Activities;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.itassetmanager.Database.DataBaseHelper;
import com.example.itassetmanager.R;

public class AddAssetActivity extends AppCompatActivity {

    private EditText etAssetName, etAssetType, etAssetDescription;
    private Button btnSubmitAsset;
    private DataBaseHelper dbHelper; // Initialize DB Helper

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_asset);

        // Link XML elements to Java
        etAssetName = findViewById(R.id.etAssetName);
        etAssetType = findViewById(R.id.etAssetType);
        etAssetDescription = findViewById(R.id.etAssetDescription);
        btnSubmitAsset = findViewById(R.id.btnSubmitAsset);

        // Initialize DatabaseHelper
        dbHelper = new DataBaseHelper(this);

        // Button click listener
        btnSubmitAsset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etAssetName.getText().toString().trim();
                String type = etAssetType.getText().toString().trim();
                String description = etAssetDescription.getText().toString().trim();

                if (name.isEmpty() || type.isEmpty() || description.isEmpty()) {
                    Toast.makeText(AddAssetActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                } else {
                    boolean success = dbHelper.insertAsset(name, type, description);
                    if (success) {
                        Toast.makeText(AddAssetActivity.this, "Asset Added Successfully", Toast.LENGTH_SHORT).show();
                        finish(); // Close screen
                    } else {
                        Toast.makeText(AddAssetActivity.this, "Failed to Add Asset", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }
}
