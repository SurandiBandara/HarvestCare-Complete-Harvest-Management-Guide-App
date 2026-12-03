package com.example.harvestcare_project;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

public class LoginActivity extends AppCompatActivity {
    EditText edtName, edtEmail;
    Button btnLogin;
    AppDatabase db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        edtName = findViewById(R.id.edtName);
        edtEmail = findViewById(R.id.edtEmail);
        btnLogin = findViewById(R.id.btnLogin);

        db = Room.databaseBuilder(getApplicationContext(), AppDatabase.class, "harvestcare-user-db")
                .fallbackToDestructiveMigration()
                .build();

        SharedPreferences pref = getSharedPreferences("HarvestCare", MODE_PRIVATE);
        if (pref.getBoolean("isLogin", false)) {
            startActivity(new Intent(LoginActivity.this, MainActivity.class));
            finish();
        }

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String name = edtName.getText().toString();
                String email = edtEmail.getText().toString();
                if (name.isEmpty() || email.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "Please fill both", Toast.LENGTH_SHORT).show();
                } else if (!email.contains("@") || !email.contains(".")) {
                    Toast.makeText(LoginActivity.this, "Enter valid email", Toast.LENGTH_SHORT).show();
                } else {
                    new Thread(new Runnable() {
                        @Override public void run() {
                            db.userDao().insert(new User(name, email));
                            runOnUiThread(new Runnable() {
                                @Override public void run() {
                                    SharedPreferences.Editor editor = pref.edit();
                                    editor.putBoolean("isLogin", true);
                                    editor.putString("userName", name);
                                    editor.putString("userEmail", email);
                                    editor.apply();
                                    Toast.makeText(LoginActivity.this, "Login Saved", Toast.LENGTH_SHORT).show();
                                    startActivity(new Intent(LoginActivity.this, MainActivity.class));
                                    finish();
                                }
                            });
                        }
                    }).start();
                }
            }
        });
    }
}