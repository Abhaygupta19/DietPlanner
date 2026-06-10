package com.techiguru.dietplanner;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Calendar;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    RecyclerView rv_diet;
    FoodAdapter adapter;
    List<FoodItem> foodList;
    
    TextView tvGreeting, tvMainGoal, tvSmartMealType, tvSmartFoodName;
    TextView tvProtein, tvCarbs, tvFats;
    ProgressBar pbCalories;
    int targetCalories, consumedCalories;
    int currentProtein, currentCarbs, currentFats;
    FoodItem suggestedMeal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Initialize Views
        rv_diet = findViewById(R.id.rv_diet);
        tvGreeting = findViewById(R.id.tv_greeting);
        tvMainGoal = findViewById(R.id.tv_main_goal);
        tvSmartMealType = findViewById(R.id.tv_smart_meal_type);
        tvSmartFoodName = findViewById(R.id.tv_smart_food_name);
        tvProtein = findViewById(R.id.tv_macro_protein);
        tvCarbs = findViewById(R.id.tv_macro_carbs);
        tvFats = findViewById(R.id.tv_macro_fats);
        pbCalories = findViewById(R.id.pb_calories);
        
        rv_diet.setLayoutManager(new LinearLayoutManager(this));
        rv_diet.setNestedScrollingEnabled(false);

        foodList = FoodDataProvider.getFoodItems();

        // Get Data from Intent or SharedPreferences
        targetCalories = getIntent().getIntExtra("target_calories", 2000);
        String dietType = getIntent().getStringExtra("diet_type");
        if (dietType == null) dietType = "Vegetarian";

        // Persist consumed data
        SharedPreferences prefs = getSharedPreferences("DietPrefs", MODE_PRIVATE);
        consumedCalories = prefs.getInt("consumed_today", 0);
        currentProtein = prefs.getInt("protein_today", 0);
        currentCarbs = prefs.getInt("carbs_today", 0);
        currentFats = prefs.getInt("fats_today", 0);

        updateAutomationUI(dietType);

        adapter = new FoodAdapter(foodList, item -> {
            Intent intent = new Intent(MainActivity.this, DietDetailActivity.class);
            intent.putExtra("food_name", item.getName());
            intent.putExtra("calories", item.getCalories());
            intent.putExtra("meal_type", item.getMealType());
            intent.putExtra("description", item.getDescription());
            startActivity(intent);
        });
        rv_diet.setAdapter(adapter);

        findViewById(R.id.iv_profile).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
            startActivity(intent);
        });

        findViewById(R.id.btn_get_suggestions).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SuggestionActivity.class);
            intent.putExtra("diet_type", getIntent().getStringExtra("diet_type"));
            intent.putExtra("target_calories", targetCalories);
            startActivity(intent);
        });

        findViewById(R.id.btn_quick_log).setOnClickListener(v -> {
            if (suggestedMeal != null) {
                consumedCalories += suggestedMeal.getCalorieValue();
                currentProtein += suggestedMeal.getProtein();
                currentCarbs += suggestedMeal.getCarbs();
                currentFats += suggestedMeal.getFats();

                SharedPreferences.Editor editor = prefs.edit();
                editor.putInt("consumed_today", consumedCalories);
                editor.putInt("protein_today", currentProtein);
                editor.putInt("carbs_today", currentCarbs);
                editor.putInt("fats_today", currentFats);
                editor.apply();

                updateProgressUI();
                Toast.makeText(this, "Logged: " + suggestedMeal.getName(), Toast.LENGTH_SHORT).show();
            }
        });

        startService(new Intent(this, MusicService.class));

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void updateAutomationUI(String dietType) {
        // 1. Time-based Greeting
        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        String greeting;
        String mealCategory;

        if (hour >= 5 && hour < 12) {
            greeting = "Good Morning";
            mealCategory = "Breakfast";
        } else if (hour >= 12 && hour < 17) {
            greeting = "Good Afternoon";
            mealCategory = "Lunch";
        } else if (hour >= 17 && hour < 21) {
            greeting = "Good Evening";
            mealCategory = "Evening";
        } else {
            greeting = "Good Night";
            mealCategory = "Post-Dinner";
        }

        tvGreeting.setText(greeting + ", Health Hero!");

        // 2. Universal Suggestion based on time and diet type
        suggestedMeal = null;
        for (FoodItem item : foodList) {
            if (item.getMealType().equalsIgnoreCase(mealCategory)) {
                if (dietType.equalsIgnoreCase("Non-Vegetarian") || 
                    item.getDietType().equalsIgnoreCase("Vegan") || 
                    (dietType.equalsIgnoreCase("Vegetarian") && !item.getDietType().equalsIgnoreCase("Non-Vegetarian")) ||
                    (dietType.equalsIgnoreCase("Vegan") && item.getDietType().equalsIgnoreCase("Vegan"))) {
                    suggestedMeal = item;
                    break;
                }
            }
        }

        if (suggestedMeal != null) {
            tvSmartMealType.setText("IDEAL " + mealCategory.toUpperCase() + " CHOICE");
            tvSmartFoodName.setText(suggestedMeal.getName());
        }

        updateProgressUI();
    }

    private void updateProgressUI() {
        tvMainGoal.setText("Goal: " + targetCalories + " kcal | Logged: " + consumedCalories);
        pbCalories.setMax(targetCalories);
        pbCalories.setProgress(consumedCalories);
        
        tvProtein.setText(currentProtein + "g");
        tvCarbs.setText(currentCarbs + "g");
        tvFats.setText(currentFats + "g");
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh preferences on resume
        SharedPreferences prefs = getSharedPreferences("DietPrefs", MODE_PRIVATE);
        consumedCalories = prefs.getInt("consumed_today", 0);
        currentProtein = prefs.getInt("protein_today", 0);
        currentCarbs = prefs.getInt("carbs_today", 0);
        currentFats = prefs.getInt("fats_today", 0);
        updateProgressUI();
    }
}
