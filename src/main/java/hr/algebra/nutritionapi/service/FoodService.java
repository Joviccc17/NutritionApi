package hr.algebra.nutritionapi.service;

import hr.algebra.nutritionapi.dto.FoodDto;
import hr.algebra.nutritionapi.dto.PagedResponse;
import hr.algebra.nutritionapi.model.FoodCategory;
import java.util.List;

public interface FoodService {
    PagedResponse<FoodDto> search(String query, int page, int size);

    FoodDto getById(Long id);

    List<FoodDto> listByCategory(FoodCategory category);

    List<String> listCategories();
}
