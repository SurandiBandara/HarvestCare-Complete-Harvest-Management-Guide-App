package com.example.harvestcare_project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button btnPre, btnPost;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btnPre = findViewById(R.id.btnPre);
        btnPost = findViewById(R.id.btnPost);

        btnPre.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Pre clicked", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity.this, VegetableListActivity.class);
                intent.putExtra("MODE", "PRE");
                startActivity(intent);
            }
        });
        btnPost.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Post clicked", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity.this, VegetableListActivity.class);
                intent.putExtra("MODE", "POST");
                startActivity(intent);
            }
        });
    }
}