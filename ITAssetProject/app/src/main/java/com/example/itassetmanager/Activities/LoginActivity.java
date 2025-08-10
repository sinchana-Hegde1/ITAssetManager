package com.example.itassetmanager.Activities;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.itassetmanager.Database.DataBaseHelper;
import com.example.itassetmanager.R;

import java.util.HashMap;

public class LoginActivity extends AppCompatActivity {

    EditText emailInput, passwordInput;
    Button loginBtn;
    DataBaseHelper db;
    String expectedRole;
    HashMap<String, String> adminCredentials = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        expectedRole = getIntent().getStringExtra("role");

        db = new DataBaseHelper(this);
        emailInput = findViewById(R.id.email);
        passwordInput = findViewById(R.id.password);
        loginBtn = findViewById(R.id.loginBtn);

        adminCredentials.put("sinchana@gmail.com", "admin123");
        adminCredentials.put("sahana2@gmail.com", "admin456");
        adminCredentials.put("keerthana@gmail.com", "admin789");
        adminCredentials.put("harshita@gmail.com", "pass1234");
        adminCredentials.put("yashaswini@gmail.com", "secure567");

        loginBtn.setOnClickListener(v -> {
            String email = emailInput.getText().toString().trim();
            String password = passwordInput.getText().toString().trim();
            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Enter email and password", Toast.LENGTH_SHORT).show();
                return;
            }


            if ("admin".equals(expectedRole)) {
                if (adminCredentials.containsKey(email) && adminCredentials.get(email).equals(password)) {
                    Intent intent = new Intent(this, AdminDashboardActivity.class);
                    intent.putExtra("email", email);
                    intent.putExtra("role", "admin");
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(this, "Invalid admin credentials", Toast.LENGTH_SHORT).show();
                }
                return;
            }

            Cursor res = db.loginUser(email, password);
            if (res != null && res.moveToFirst()) {
                String actualRole = res.getString(res.getColumnIndexOrThrow("role"));
                res.close();
                if (!actualRole.equals(expectedRole)) {
                    Toast.makeText(this, "Unauthorized: You're a " + actualRole, Toast.LENGTH_SHORT).show();
                    return;
                }
                Intent intent = new Intent(this, UserDashboardActivity.class);
                intent.putExtra("email", email);
                intent.putExtra("role", actualRole);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
