package hr.algebra.nutritionapi.controller;

import hr.algebra.nutritionapi.dto.MealDto;
import hr.algebra.nutritionapi.dto.SuggestionCriteria;
import hr.algebra.nutritionapi.model.DietType;
import hr.algebra.nutritionapi.model.HealthGoal;
import hr.algebra.nutritionapi.model.MealTime;
import hr.algebra.nutritionapi.service.MealService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MealSuggestionController {
    private final MealService mealService;

    public MealSuggestionController(MealService mealService) {
        this.mealService = mealService;
    }

    @GetMapping("/api/suggestions")
    public List<MealDto> suggestions(
            @RequestParam(required = false) DietType dietType,
            @RequestParam(required = false) HealthGoal healthGoal,
            @RequestParam(required = false) MealTime mealTime,
            @RequestParam(required = false) Double minCalories,
            @RequestParam(required = false) Double maxCalories,
            @RequestParam(required = false) Double minProtein,
            @RequestParam(required = false) String sort,
            @RequestParam(defaultValue = "10") int limit
    ) {
        SuggestionCriteria criteria = new SuggestionCriteria(
                dietType, healthGoal, mealTime, minCalories, maxCalories, minProtein, sort, limit);
        return mealService.suggest(criteria);
    }

    @GetMapping("/api/meals/{id}")
    public MealDto getById(@PathVariable Long id) {
        return mealService.getById(id);
    }
}
