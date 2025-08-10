package com.example.itassetmanager.Activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.itassetmanager.Database.DataBaseHelper;
import com.example.itassetmanager.R;

import java.util.ArrayList;

public class ViewRequestsActivity extends AppCompatActivity {

    private ListView requestListView;
    private Button btnBackToDashboard;
    private DataBaseHelper dbHelper;
    private ArrayList<String> requestList;
    private String email, role;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_requests);

        email = getIntent().getStringExtra("email");
        role = getIntent().getStringExtra("role");

        if (email == null || role == null) {
            Toast.makeText(this, "Missing user information", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        requestListView = findViewById(R.id.requestListView);
        btnBackToDashboard = findViewById(R.id.btnBackToDashboard);
        dbHelper = new DataBaseHelper(this);

        if ("admin".equalsIgnoreCase(role)) {
            requestList = dbHelper.getAllRequests();
        } else {
            requestList = dbHelper.getRequestsByUser(email);
        }

        if (requestList == null || requestList.isEmpty()) {
            Toast.makeText(this, "No requests found", Toast.LENGTH_SHORT).show();
        } else {
            ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_list_item_1, requestList);
            requestListView.setAdapter(adapter);
        }

        btnBackToDashboard.setOnClickListener(v -> {
            Intent intent = "admin".equalsIgnoreCase(role)
                    ? new Intent(this, AdminDashboardActivity.class)
                    : new Intent(this, UserDashboardActivity.class);
            intent.putExtra("email", email);
            intent.putExtra("role", role);
            startActivity(intent);
            finish();
        });
    }
}
