package com.techiguru.dietplanner;

public class FoodItem {
    private String name;
    private String calories;
    private String mealType;
    private String description;
    private String dietType; // "Vegetarian", "Non-Vegetarian", "Vegan"
    private int protein; // in grams
    private int carbs; // in grams
    private int fats; // in grams

    public FoodItem(String name, String calories, String mealType, String description, String dietType, int protein, int carbs, int fats) {
        this.name = name;
        this.calories = calories;
        this.mealType = mealType;
        this.description = description;
        this.dietType = dietType;
        this.protein = protein;
        this.carbs = carbs;
        this.fats = fats;
    }

    public String getName() {
        return name;
    }

    public String getCalories() {
        return calories;
    }

    public String getMealType() {
        return mealType;
    }

    public String getDescription() {
        return description;
    }

    public String getDietType() {
        return dietType;
    }

    public int getProtein() {
        return protein;
    }

    public int getCarbs() {
        return carbs;
    }

    public int getFats() {
        return fats;
    }

    public int getCalorieValue() {
        try {
            return Integer.parseInt(calories.split(" ")[0]);
        } catch (Exception e) {
            return 0;
        }
    }
}
