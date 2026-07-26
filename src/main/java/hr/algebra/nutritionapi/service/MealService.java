package hr.algebra.nutritionapi.service;

import hr.algebra.nutritionapi.dto.MealDto;
import hr.algebra.nutritionapi.dto.SuggestionCriteria;
import java.util.List;

public interface MealService {
    List<MealDto> suggest(SuggestionCriteria criteria);

    MealDto getById(Long id);
}
