package hr.algebra.nutritionapi.mapper;

import hr.algebra.nutritionapi.dto.IngredientDto;
import hr.algebra.nutritionapi.dto.MealDto;
import hr.algebra.nutritionapi.model.Meal;
import org.springframework.stereotype.Component;

@Component
public class MealMapper {
    public MealDto toDto(Meal meal) {
        return new MealDto(
                meal.getId(),
                meal.getName(),
                meal.getDescription(),
                meal.getInstructions(),
                meal.getTotalCalories(),
                meal.getTotalProtein(),
                meal.getTotalCarbs(),
                meal.getTotalFat(),
                meal.getMealTimes(),
                meal.getDietTypes(),
                meal.getHealthGoals(),
                meal.getIngredients().stream()
                        .map(i -> new IngredientDto(i.getName(), i.getQuantityG()))
                        .toList()
        );
    }
}
