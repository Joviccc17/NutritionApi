package hr.algebra.nutritionapi.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import hr.algebra.nutritionapi.dto.MealDto;
import hr.algebra.nutritionapi.exception.ResourceNotFoundException;
import hr.algebra.nutritionapi.model.DietType;
import hr.algebra.nutritionapi.model.HealthGoal;
import hr.algebra.nutritionapi.model.MealTime;
import hr.algebra.nutritionapi.service.MealService;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(MealSuggestionController.class)
class MealSuggestionControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private MealService mealService;

    private static MealDto sampleMeal() {
        return new MealDto(1L, "Doručak", "opis", "upute", 350, 15, 40, 10,
                Set.of(MealTime.BREAKFAST), Set.of(DietType.VEGETARIAN), Set.of(HealthGoal.WEIGHT_LOSS), List.of());
    }

    @Test
    void suggestions_withValidFilters_returns200() throws Exception {
        when(mealService.suggest(any())).thenReturn(List.of(sampleMeal()));

        mockMvc.perform(get("/api/suggestions")
                        .param("mealTime", "BREAKFAST")
                        .param("maxCalories", "400")
                        .param("dietType", "VEGETARIAN"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Doručak")));
    }

    @Test
    void suggestions_withBadEnum_returns400() throws Exception {
        mockMvc.perform(get("/api/suggestions").param("mealTime", "NOT_A_MEALTIME"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getMealById_whenMissing_returns404() throws Exception {
        when(mealService.getById(999L)).thenThrow(new ResourceNotFoundException("Meal with id 999 not found"));

        mockMvc.perform(get("/api/meals/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void getMealById_whenFound_returns200() throws Exception {
        when(mealService.getById(1L)).thenReturn(sampleMeal());

        mockMvc.perform(get("/api/meals/1"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Doručak")));
    }
}
