package com.example.harvestcare_project;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button btnPre, btnPost, btnMenu;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btnPre = findViewById(R.id.btnPre);
        btnPost = findViewById(R.id.btnPost);
        btnMenu = findViewById(R.id.btnMenu);

        btnPre.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, VegetableListActivity.class);
                intent.putExtra("MODE", "PRE");
                startActivity(intent);
            }
        });
        btnPost.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, VegetableListActivity.class);
                intent.putExtra("MODE", "POST");
                startActivity(intent);
            }
        });

        btnMenu.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                PopupMenu popup = new PopupMenu(MainActivity.this, btnMenu);
                popup.getMenuInflater().inflate(R.menu.main_menu, popup.getMenu());
                popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override public boolean onMenuItemClick(MenuItem item) {
                        int id = item.getItemId();
                        if (id == R.id.menu_logout) {
                            SharedPreferences pref = getSharedPreferences("HarvestCare", MODE_PRIVATE);
                            SharedPreferences.Editor editor = pref.edit();
                            editor.clear();
                            editor.apply();
                            Toast.makeText(MainActivity.this, "Logged out", Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                            startActivity(intent);
                            finish();
                            return true;
                        } else if (id == R.id.menu_settings) {
                            startActivity(new Intent(MainActivity.this, SettingsActivity.class));
                            return true;
                        } else if (id == R.id.menu_about) {
                            startActivity(new Intent(MainActivity.this, AboutActivity.class));
                            return true;
                        }
                        return false;
                    }
                });
                popup.show();
            }
        });
    }
}