package com.example.itassetmanager.Activities;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.itassetmanager.Database.DataBaseHelper;
import com.example.itassetmanager.R;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AssignAssetActivity extends AppCompatActivity {

    EditText assetNameInput, assignedToInput;
    Button assignButton;
    DataBaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_assign_asset); // Layout file you need to create

        assetNameInput = findViewById(R.id.editAssetName);
        assignedToInput = findViewById(R.id.editAssignedTo);
        assignButton = findViewById(R.id.btnAssign);

        dbHelper = new DataBaseHelper(this);

        assignButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String assetName = assetNameInput.getText().toString().trim();
                String assignedTo = assignedToInput.getText().toString().trim();
                String assignDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());

                if (assetName.isEmpty() || assignedTo.isEmpty()) {
                    Toast.makeText(AssignAssetActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean inserted = dbHelper.insertAssignment(assetName, assignedTo, assignDate);
                if (inserted) {
                    Toast.makeText(AssignAssetActivity.this, "Asset Assigned Successfully!", Toast.LENGTH_SHORT).show();
                    finish(); // This will return to AdminDashboardActivity
                }
                else {
                    Toast.makeText(AssignAssetActivity.this, "Assignment Failed", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
