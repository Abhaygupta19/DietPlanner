package com.techiguru.dietplanner;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SuggestionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_suggestion);

        String dietType = getIntent().getStringExtra("diet_type");
        int targetCalories = getIntent().getIntExtra("target_calories", 2000);

        RecyclerView rvSuggestions = findViewById(R.id.rv_suggestions);
        rvSuggestions.setLayoutManager(new LinearLayoutManager(this));

        List<FoodItem> recommendations = FoodDataProvider.getSuggestions(dietType, targetCalories / 3); // Suggest small meals

        FoodAdapter adapter = new FoodAdapter(recommendations, item -> {
            Intent intent = new Intent(SuggestionActivity.this, DietDetailActivity.class);
            intent.putExtra("food_name", item.getName());
            intent.putExtra("calories", item.getCalories());
            intent.putExtra("meal_type", item.getMealType());
            intent.putExtra("description", item.getDescription());
            startActivity(intent);
        });

        rvSuggestions.setAdapter(adapter);

        findViewById(R.id.btn_suggest_back).setOnClickListener(v -> finish());
    }
}
