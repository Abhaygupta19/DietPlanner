package com.techiguru.dietplanner;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FoodDataProvider {
    public static List<FoodItem> getFoodItems() {
        List<FoodItem> foodList = new ArrayList<>();
        // Vegan Suggestions
        foodList.add(new FoodItem("Warm water", "0 kcal", "Early Morning", "Hydrates the body and kickstarts metabolism.", "Vegan", 0, 0, 0));
        foodList.add(new FoodItem("Soaked almonds", "50 kcal", "Early Morning", "Rich in vitamin E and healthy fats.", "Vegan", 2, 1, 4));
        foodList.add(new FoodItem("Poha (Flattened Rice)", "250 kcal", "Breakfast", "Light, easy to digest, and rich in iron.", "Vegan", 4, 45, 6));
        foodList.add(new FoodItem("Tofu Stir Fry", "180 kcal", "Lunch", "Excellent plant-based protein source.", "Vegan", 15, 5, 10));
        foodList.add(new FoodItem("Apple", "95 kcal", "Mid-Day", "Packed with fiber and vitamin C.", "Vegan", 0, 25, 0));
        foodList.add(new FoodItem("Lentil Soup (Dal)", "150 kcal", "Dinner", "Good source of protein and fiber.", "Vegan", 9, 20, 1));

        // Vegetarian Suggestions
        foodList.add(new FoodItem("Oats with Milk", "300 kcal", "Breakfast", "High in fiber, keeps you full for longer.", "Vegetarian", 12, 50, 8));
        foodList.add(new FoodItem("Paneer Butter Masala", "350 kcal", "Lunch", "Rich in calcium and protein.", "Vegetarian", 18, 10, 25));
        foodList.add(new FoodItem("Curd (Yogurt)", "100 kcal", "Lunch", "Probiotic that helps in digestion.", "Vegetarian", 5, 6, 4));
        foodList.add(new FoodItem("Warm milk", "120 kcal", "Post-Dinner", "Helps in better sleep.", "Vegetarian", 8, 12, 5));

        // Non-Vegetarian Suggestions
        foodList.add(new FoodItem("Boiled Eggs (2)", "140 kcal", "Breakfast", "Excellent source of high-quality protein.", "Non-Vegetarian", 12, 1, 10));
        foodList.add(new FoodItem("Grilled Chicken Breast", "250 kcal", "Lunch", "Lean protein for muscle repair.", "Non-Vegetarian", 31, 0, 4));
        foodList.add(new FoodItem("Salmon with Broccoli", "400 kcal", "Dinner", "Rich in Omega-3 fatty acids.", "Non-Vegetarian", 25, 10, 20));
        
        return foodList;
    }

    public static List<FoodItem> getSuggestions(String dietType, int maxCalories) {
        return getFoodItems().stream()
                .filter(item -> {
                    boolean typeMatch = false;
                    if ("Vegan".equalsIgnoreCase(dietType)) {
                        typeMatch = item.getDietType().equalsIgnoreCase("Vegan");
                    } else if ("Vegetarian".equalsIgnoreCase(dietType)) {
                        typeMatch = item.getDietType().equalsIgnoreCase("Vegetarian") || item.getDietType().equalsIgnoreCase("Vegan");
                    } else if ("Non-Vegetarian".equalsIgnoreCase(dietType)) {
                        typeMatch = true; // Non-veg can eat anything
                    }
                    return typeMatch && item.getCalorieValue() <= maxCalories;
                })
                .collect(Collectors.toList());
    }
}
