package com.techiguru.dietplanner;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DietDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_diet_detail);

        TextView tvName = findViewById(R.id.tv_detail_name);
        TextView tvMeal = findViewById(R.id.tv_detail_meal);
        TextView tvCalories = findViewById(R.id.tv_detail_calories);
        TextView tvDescription = findViewById(R.id.tv_description);
        Button btnBack = findViewById(R.id.btn_back);

        String name = getIntent().getStringExtra("food_name");
        String meal = getIntent().getStringExtra("meal_type");
        String calories = getIntent().getStringExtra("calories");
        String description = getIntent().getStringExtra("description");

        tvName.setText(name);
        tvMeal.setText(meal);
        tvCalories.setText("Total Calories: " + calories);
        tvDescription.setText(description);

        findViewById(R.id.btn_detail_back).setOnClickListener(v -> finish());
        btnBack.setOnClickListener(v -> finish());
    }
}
