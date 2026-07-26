package hr.algebra.nutritionapi.service;

import hr.algebra.nutritionapi.dto.MealDto;
import hr.algebra.nutritionapi.dto.SuggestionCriteria;
import hr.algebra.nutritionapi.exception.ResourceNotFoundException;
import hr.algebra.nutritionapi.mapper.MealMapper;
import hr.algebra.nutritionapi.model.Meal;
import hr.algebra.nutritionapi.repository.MealRepository;
import hr.algebra.nutritionapi.repository.MealSpecifications;
import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class MealServiceImpl implements MealService {
    private final MealRepository mealRepository;
    private final MealMapper mealMapper;

    public MealServiceImpl(MealRepository mealRepository, MealMapper mealMapper) {
        this.mealRepository = mealRepository;
        this.mealMapper = mealMapper;
    }

    @Override
    public List<MealDto> suggest(SuggestionCriteria criteria) {
        Specification<Meal> spec = Specification
                .where(MealSpecifications.hasDietType(criteria.dietType()))
                .and(MealSpecifications.hasHealthGoal(criteria.healthGoal()))
                .and(MealSpecifications.hasMealTime(criteria.mealTime()))
                .and(MealSpecifications.minCalories(criteria.minCalories()))
                .and(MealSpecifications.maxCalories(criteria.maxCalories()))
                .and(MealSpecifications.minProtein(criteria.minProtein()));

        Sort sort = "protein".equalsIgnoreCase(criteria.sort())
                ? Sort.by(Sort.Direction.DESC, "totalProtein")
                : Sort.by(Sort.Direction.ASC, "totalCalories");

        int size = Math.max(1, criteria.limit());
        PageRequest pageRequest = PageRequest.of(0, size, sort);

        return mealRepository.findAll(spec, pageRequest)
                .map(mealMapper::toDto)
                .getContent();
    }

    @Override
    public MealDto getById(Long id) {
        Meal meal = mealRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Meal with id %d not found".formatted(id)));
        return mealMapper.toDto(meal);
    }
}
