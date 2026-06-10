package com.techiguru.dietplanner;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class OnboardingMetricsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding_metrics);

        String gender = getIntent().getStringExtra("gender");
        String dietType = getIntent().getStringExtra("dietType");

        EditText etAge = findViewById(R.id.et_onboarding_age);
        EditText etHeight = findViewById(R.id.et_onboarding_height);
        EditText etWeight = findViewById(R.id.et_onboarding_weight);
        Spinner spinnerActivity = findViewById(R.id.spinner_activity);
        Button btnCalculate = findViewById(R.id.btn_calculate_calories);

        findViewById(R.id.btn_metrics_back).setOnClickListener(v -> finish());

        btnCalculate.setOnClickListener(v -> {
            String ageStr = etAge.getText().toString();
            String heightStr = etHeight.getText().toString();
            String weightStr = etWeight.getText().toString();

            if (ageStr.isEmpty() || heightStr.isEmpty() || weightStr.isEmpty()) {
                Toast.makeText(this, "Please enter all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            int age = Integer.parseInt(ageStr);
            double height = Double.parseDouble(heightStr);
            double weight = Double.parseDouble(weightStr);
            int activityIndex = spinnerActivity.getSelectedItemPosition();

            // Mifflin-St Jeor BMR
            double bmr;
            if ("Male".equalsIgnoreCase(gender)) {
                bmr = (10 * weight) + (6.25 * height) - (5 * age) + 5;
            } else {
                bmr = (10 * weight) + (6.25 * height) - (5 * age) - 161;
            }

            // TDEE Multipliers
            double[] multipliers = {1.2, 1.375, 1.55, 1.725, 1.9};
            int targetCalories = (int) (bmr * multipliers[activityIndex]);

            Intent intent = new Intent(this, MainActivity.class);
            intent.putExtra("target_calories", targetCalories);
            intent.putExtra("gender", gender);
            intent.putExtra("diet_type", dietType);
            startActivity(intent);
            finishAffinity();
        });
    }
}
