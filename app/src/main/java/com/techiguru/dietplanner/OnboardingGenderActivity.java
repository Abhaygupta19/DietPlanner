package com.techiguru.dietplanner;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class OnboardingGenderActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding_gender);

        CardView cardMale = findViewById(R.id.card_male);
        CardView cardFemale = findViewById(R.id.card_female);

        cardMale.setOnClickListener(v -> navigateToDiet("Male"));
        cardFemale.setOnClickListener(v -> navigateToDiet("Female"));
    }

    private void navigateToDiet(String gender) {
        Intent intent = new Intent(this, OnboardingDietActivity.class);
        intent.putExtra("gender", gender);
        startActivity(intent);
    }
}
