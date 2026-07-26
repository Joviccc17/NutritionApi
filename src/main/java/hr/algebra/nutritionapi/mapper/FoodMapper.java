package hr.algebra.nutritionapi.mapper;

import hr.algebra.nutritionapi.dto.FoodDto;
import hr.algebra.nutritionapi.model.Food;
import org.springframework.stereotype.Component;

@Component
public class FoodMapper {
    public FoodDto toDto(Food food) {
        return new FoodDto(
                food.getId(),
                food.getName(),
                food.getCategory(),
                food.getCaloriesPer100g(),
                food.getProteinPer100g(),
                food.getCarbsPer100g(),
                food.getFatPer100g(),
                food.getFiberPer100g(),
                food.getServingSizeG(),
                food.getUsdaId()
        );
    }
}
