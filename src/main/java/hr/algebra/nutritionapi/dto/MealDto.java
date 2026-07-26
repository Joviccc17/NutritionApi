package hr.algebra.nutritionapi.dto;

import hr.algebra.nutritionapi.model.DietType;
import hr.algebra.nutritionapi.model.HealthGoal;
import hr.algebra.nutritionapi.model.MealTime;
import java.util.List;
import java.util.Set;

public record MealDto(
        Long id,
        String name,
        String description,
        String instructions,
        double totalCalories,
        double totalProtein,
        double totalCarbs,
        double totalFat,
        Set<MealTime> mealTimes,
        Set<DietType> dietTypes,
        Set<HealthGoal> healthGoals,
        List<IngredientDto> ingredients
) {
}
