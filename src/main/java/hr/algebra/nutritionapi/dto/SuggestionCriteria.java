package hr.algebra.nutritionapi.dto;

import hr.algebra.nutritionapi.model.DietType;
import hr.algebra.nutritionapi.model.HealthGoal;
import hr.algebra.nutritionapi.model.MealTime;

public record SuggestionCriteria(
        DietType dietType,
        HealthGoal healthGoal,
        MealTime mealTime,
        Double minCalories,
        Double maxCalories,
        Double minProtein,
        String sort,
        int limit
) {
}
