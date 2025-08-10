package com.example.itassetmanager.Activities;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.itassetmanager.Database.DataBaseHelper;
import com.example.itassetmanager.R;

public class TransferAssetActivity extends AppCompatActivity {

    EditText editTextAssetName, editTextNewOwner, editTextTransferDate;
    Button buttonTransfer;
    DataBaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transfer_asset);

        editTextAssetName = findViewById(R.id.editTextAssetName);
        editTextNewOwner = findViewById(R.id.editTextNewOwner);
        editTextTransferDate = findViewById(R.id.editTextTransferDate);
        buttonTransfer = findViewById(R.id.buttonTransfer);
        dbHelper = new DataBaseHelper(this);

        buttonTransfer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String assetName = editTextAssetName.getText().toString().trim();
                String newOwner = editTextNewOwner.getText().toString().trim();
                String transferDate = editTextTransferDate.getText().toString().trim();

                if (assetName.isEmpty() || newOwner.isEmpty() || transferDate.isEmpty()) {
                    Toast.makeText(TransferAssetActivity.this, "All fields are required", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean result = dbHelper.insertAssignment(assetName, newOwner, transferDate);
                if (result) {
                    Toast.makeText(TransferAssetActivity.this, "Asset transferred successfully", Toast.LENGTH_SHORT).show();
                    finish(); // Goes back to AdminDashboardActivity
                }
                else {
                    Toast.makeText(TransferAssetActivity.this, "Transfer failed", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
