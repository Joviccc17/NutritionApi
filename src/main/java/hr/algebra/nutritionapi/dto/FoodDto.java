package hr.algebra.nutritionapi.dto;

import hr.algebra.nutritionapi.model.FoodCategory;

public record FoodDto(
        Long id,
        String name,
        FoodCategory category,
        double caloriesPer100g,
        double proteinPer100g,
        double carbsPer100g,
        double fatPer100g,
        double fiberPer100g,
        Double servingSizeG,
        String usdaId
) {
}
