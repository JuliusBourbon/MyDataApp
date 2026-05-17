package com.example.mydataapp;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText atUsername, atPassword;
    private Button loginBtn, cancelBtn;

    SharedPreferences sharedPreferences;
    public static final String MyPREFERENCES = "mypreference";
    public static final String IS_LOGGED_IN = "isLoggedIn";

    public void showErrorLogin(){
        Toast.makeText(this, "User dan Password Tidak Boleh Kosong", Toast.LENGTH_SHORT).show();
    }
    public void successLogin(){
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(IS_LOGGED_IN, true);
        editor.commit();
        Toast.makeText(this, "Anda Berhasil Login", Toast.LENGTH_SHORT).show();
        Intent intentDashboard = new Intent(MainActivity.this, Dashboard.class);
        startActivity(intentDashboard);
        finish();
    }
    public void errorLogin(){
        Toast.makeText(this, "Username dan Password Salah", Toast.LENGTH_SHORT).show();
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });

        atUsername = (EditText) findViewById(R.id.username);
        atPassword = (EditText) findViewById(R.id.password);
        loginBtn = (Button) findViewById(R.id.login);
        cancelBtn = (Button) findViewById(R.id.cancel);

        sharedPreferences = getSharedPreferences(MyPREFERENCES, Context.MODE_PRIVATE);

        boolean statusLogin = sharedPreferences.getBoolean(IS_LOGGED_IN, false);
        if (statusLogin) {
            Intent intent = new Intent(MainActivity.this, Dashboard.class);
            startActivity(intent);
        }

        loginBtn.setOnClickListener(v -> {
            String nama = atUsername.getText().toString().trim();
            String pass = atPassword.getText().toString().trim();
            if (nama.isEmpty() || pass.isEmpty()) {
                showErrorLogin();
            } else {
                if (nama.equals("admin") && pass.equals("admin123")){
                    successLogin();
                } else {
                    errorLogin();
                }
            }
        });

        cancelBtn.setOnClickListener(v -> {
            atUsername.setText("");
            atPassword.setText("");
        });
    }
}