package com.example.harvestcare_project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class VegetableListActivity extends AppCompatActivity {
    TextView tvTitle;
    Button btnTomato, btnCarrot, btnCabbage, btnBrinjal, btnBack;
    String mode;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);
        tvTitle = findViewById(R.id.tvTitle);
        btnTomato = findViewById(R.id.btnV1);
        btnCarrot = findViewById(R.id.btnV2);
        btnCabbage = findViewById(R.id.btnV3);
        btnBrinjal = findViewById(R.id.btnV4);
        btnBack = findViewById(R.id.btnBack);

        mode = getIntent().getStringExtra("MODE");
        if (mode.equals("PRE")) { tvTitle.setText("Pre Harvesting - Select Vegetable"); }
        else { tvTitle.setText("Post Harvesting - Select Vegetable"); }

        // Back button - go back to Dashboard
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                finish();
            }
        });

        btnTomato.setOnClickListener(new View.OnClickListener() { @Override public void onClick(View v) { openDetail("Tomato"); } });
        btnCarrot.setOnClickListener(new View.OnClickListener() { @Override public void onClick(View v) { openDetail("Carrot"); } });
        btnCabbage.setOnClickListener(new View.OnClickListener() { @Override public void onClick(View v) { openDetail("Cabbage"); } });
        btnBrinjal.setOnClickListener(new View.OnClickListener() { @Override public void onClick(View v) { openDetail("Brinjal"); } });
    }
    public void openDetail(String vegetable) {
        Intent intent = new Intent(VegetableListActivity.this, DetailActivity.class);
        intent.putExtra("MODE", mode);
        intent.putExtra("VEGETABLE", vegetable);
        startActivity(intent);
    }
}