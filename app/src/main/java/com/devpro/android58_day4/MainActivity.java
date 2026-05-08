package com.devpro.android58_day4;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";
    private EditText edtUserName;
    private EditText edtPassword;
    private Button btnLogin;
    private ImageView imgLogo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtUserName = findViewById(R.id.edtUserName);
        edtPassword = findViewById(R.id.edtPassword);
        btnLogin = findViewById(R.id.btnLogin);
        imgLogo = findViewById(R.id.imgLogo);

        btnLogin.setOnClickListener(view -> {
            String userName = edtUserName.getText().toString();
            String password = edtPassword.getText().toString();

            if (userName.equals("admin") && password.equals("123456")) {
                // Login successful
                Toast.makeText(MainActivity.this, "Login successful!", Toast.LENGTH_SHORT).show();
                Log.d(TAG, "Login successful!");
            } else {
                // Login failed
                Log.d(TAG, "Login failed. Please try again.");
                Toast.makeText(MainActivity.this, "Login failed. Please try again", Toast.LENGTH_SHORT).show();
            }
        });

        Glide.with(this)
                .load("https://chimviet360.com/wp-content/uploads/2026/01/anh-vuong-lam-4k-29.jpg")
                .placeholder(R.drawable.ic_launcher_background)
                .into(imgLogo);
    }
}