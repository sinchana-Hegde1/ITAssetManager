package com.example.itassetmanager.Activities;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.itassetmanager.Database.DataBaseHelper;
import com.example.itassetmanager.R;

public class DeleteAssetActivity extends AppCompatActivity {

    EditText editTextDeleteAssetName;
    Button buttonDeleteAsset;
    DataBaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_asset);

        editTextDeleteAssetName = findViewById(R.id.editTextDeleteAssetName);
        buttonDeleteAsset = findViewById(R.id.buttonDeleteAsset);
        dbHelper = new DataBaseHelper(this);

        buttonDeleteAsset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String assetName = editTextDeleteAssetName.getText().toString().trim();
                if (assetName.isEmpty()) {
                    Toast.makeText(DeleteAssetActivity.this, "Enter asset name", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean deleted = dbHelper.deleteAssetByName(assetName);
                if (deleted) {
                    Toast.makeText(DeleteAssetActivity.this, "Asset deleted", Toast.LENGTH_SHORT).show();
                    finish(); // Return to AdminDashboardActivity
                }
                else {
                    Toast.makeText(DeleteAssetActivity.this, "Asset not found", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
