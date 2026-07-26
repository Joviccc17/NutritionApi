package hr.algebra.nutritionapi.controller;

import hr.algebra.nutritionapi.dto.FoodDto;
import hr.algebra.nutritionapi.dto.PagedResponse;
import hr.algebra.nutritionapi.model.FoodCategory;
import hr.algebra.nutritionapi.service.FoodService;
import jakarta.validation.constraints.Size;
import java.util.List;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/foods")
@Validated
public class FoodController {
    private final FoodService foodService;

    public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    @GetMapping("/search")
    public PagedResponse<FoodDto> search(
            @RequestParam @Size(min = 2, message = "must be at least 2 characters") String query,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        return foodService.search(query, page, size);
    }

    @GetMapping("/categories")
    public List<String> categories() {
        return foodService.listCategories();
    }

    @GetMapping("/{id}")
    public FoodDto getById(@PathVariable Long id) {
        return foodService.getById(id);
    }

    @GetMapping
    public List<FoodDto> byCategory(@RequestParam(required = false) FoodCategory category) {
        return foodService.listByCategory(category);
    }
}
