package com.example.harvestcare_project;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {
    TextView tvName, tvGuide;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        tvName = findViewById(R.id.tvVegName);
        tvGuide = findViewById(R.id.tvGuide);
        String mode = getIntent().getStringExtra("MODE");
        String vegetable = getIntent().getStringExtra("VEGETABLE");
        tvName.setText(vegetable);
        String guide = "";
        if (vegetable.equals("Tomato")) {
            if (mode.equals("PRE")) { guide = "When to Harvest: \nEarly morning 6-9 AM. \n\nSigns: \nRed colour, firm, shiny skin. \n\nHow to Harvest: \nPick gently by hand. Do not squeeze. Use a clean basket."; }
            else { guide = "Cleaning: \nWipe with dry cloth. Do not wash. \n\nSorting: \nRemove damaged tomatoes. \n\nPacking and Storage: \nPack in a crate. Keep in cool shade. Use within 5-7 days."; }
        } else if (vegetable.equals("Carrot")) {
            if (mode.equals("PRE")) { guide = "When to Harvest: \nAfter 70-90 days. Morning time. \n\nSigns: \nTop is 2-3 cm wide, bright orange. \n\nHow to Harvest: \nPull gently by leaves."; }
            else { guide = "Cleaning: \nWash with clean water. Dry in shade. \n\nSorting: \nRemove broken carrots. \n\nPacking and Storage: \nPack in a bag. Keep in cool place. Use within 2 weeks."; }
        } else if (vegetable.equals("Cabbage")) {
            if (mode.equals("PRE")) { guide = "When to Harvest: \nAfter 70-100 days. Morning time. \n\nSigns: \nHead is hard, about 1 kg. \n\nHow to Harvest: \nCut with a knife. Keep 2 outer leaves."; }
            else { guide = "Cleaning: \nRemove dirty outer leaves. Do not wash. \n\nSorting: \nRemove heads with black spots. \n\nPacking and Storage: \nPack in crate. Keep in cool shade. Use within 4-5 days."; }
        } else if (vegetable.equals("Brinjal")) {
            if (mode.equals("PRE")) { guide = "When to Harvest: \nAfter 60 days. Pick every 3-4 days. \n\nSigns: \nShiny purple skin, firm. \n\nHow to Harvest: \nCut stem with knife. Hold by stem."; }
            else { guide = "Cleaning: \nWipe with dry cloth. \n\nSorting: \nRemove dull or soft ones. \n\nPacking and Storage: \nPack in shallow crate. Keep at room temperature. Use within 5 days."; }
        }
        tvGuide.setText(guide);
    }
}