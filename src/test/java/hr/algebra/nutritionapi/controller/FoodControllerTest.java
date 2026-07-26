package hr.algebra.nutritionapi.controller;

import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import hr.algebra.nutritionapi.dto.FoodDto;
import hr.algebra.nutritionapi.dto.PagedResponse;
import hr.algebra.nutritionapi.exception.ResourceNotFoundException;
import hr.algebra.nutritionapi.model.FoodCategory;
import hr.algebra.nutritionapi.service.FoodService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(FoodController.class)
class FoodControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private FoodService foodService;

    @Test
    void search_withValidQuery_returns200() throws Exception {
        FoodDto jabuka = new FoodDto(1L, "Jabuka", FoodCategory.FRUIT, 52, 0.3, 14, 0.2, 2.4, 182.0, null);
        when(foodService.search(eq("jab"), anyInt(), anyInt()))
                .thenReturn(new PagedResponse<>(List.of(jabuka), 0, 20, 1, 1));

        mockMvc.perform(get("/api/foods/search").param("query", "jab"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Jabuka")));
    }

    @Test
    void search_withTooShortQuery_returns400() throws Exception {
        mockMvc.perform(get("/api/foods/search").param("query", "a"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getById_whenMissing_returns404() throws Exception {
        when(foodService.getById(999L)).thenThrow(new ResourceNotFoundException("Food with id 999 not found"));

        mockMvc.perform(get("/api/foods/999"))
                .andExpect(status().isNotFound())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("not found")));
    }

    @Test
    void getById_whenFound_returns200() throws Exception {
        FoodDto jabuka = new FoodDto(1L, "Jabuka", FoodCategory.FRUIT, 52, 0.3, 14, 0.2, 2.4, 182.0, null);
        when(foodService.getById(1L)).thenReturn(jabuka);

        mockMvc.perform(get("/api/foods/1"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    void byCategory_withInvalidEnum_returns400() throws Exception {
        mockMvc.perform(get("/api/foods").param("category", "NOT_A_CATEGORY"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void byCategory_withValidEnum_returns200() throws Exception {
        when(foodService.listByCategory(FoodCategory.FRUIT)).thenReturn(List.of());

        mockMvc.perform(get("/api/foods").param("category", "FRUIT"))
                .andExpect(status().isOk());
    }
}
