package com.techiguru.dietplanner;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class OnboardingDietActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding_diet);

        String gender = getIntent().getStringExtra("gender");

        CardView cardVeg = findViewById(R.id.card_veg);
        CardView cardNonVeg = findViewById(R.id.card_non_veg);
        CardView cardVegan = findViewById(R.id.card_vegan);

        findViewById(R.id.btn_diet_back).setOnClickListener(v -> finish());

        cardVeg.setOnClickListener(v -> navigateToMetrics(gender, "Vegetarian"));
        cardNonVeg.setOnClickListener(v -> navigateToMetrics(gender, "Non-Vegetarian"));
        cardVegan.setOnClickListener(v -> navigateToMetrics(gender, "Vegan"));
    }

    private void navigateToMetrics(String gender, String dietType) {
        Intent intent = new Intent(this, OnboardingMetricsActivity.class);
        intent.putExtra("gender", gender);
        intent.putExtra("dietType", dietType);
        startActivity(intent);
    }
}
