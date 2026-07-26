package hr.algebra.nutritionapi.service;

import hr.algebra.nutritionapi.dto.FoodDto;
import hr.algebra.nutritionapi.dto.PagedResponse;
import hr.algebra.nutritionapi.exception.ResourceNotFoundException;
import hr.algebra.nutritionapi.mapper.FoodMapper;
import hr.algebra.nutritionapi.model.Food;
import hr.algebra.nutritionapi.model.FoodCategory;
import hr.algebra.nutritionapi.repository.FoodRepository;
import java.util.Comparator;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class FoodServiceImpl implements FoodService {
    private final FoodRepository foodRepository;
    private final FoodMapper foodMapper;

    public FoodServiceImpl(FoodRepository foodRepository, FoodMapper foodMapper) {
        this.foodRepository = foodRepository;
        this.foodMapper = foodMapper;
    }

    @Override
    public PagedResponse<FoodDto> search(String query, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<FoodDto> result = foodRepository.findByNameContainingIgnoreCase(query, pageable)
                .map(foodMapper::toDto);
        return PagedResponse.of(result);
    }

    @Override
    public FoodDto getById(Long id) {
        Food food = foodRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Food with id %d not found".formatted(id)));
        return foodMapper.toDto(food);
    }

    @Override
    public List<FoodDto> listByCategory(FoodCategory category) {
        List<Food> foods = category == null ? foodRepository.findAll() : foodRepository.findByCategory(category);
        return foods.stream()
                .map(foodMapper::toDto)
                .toList();
    }

    @Override
    public List<String> listCategories() {
        return foodRepository.findAll().stream()
                .map(Food::getCategory)
                .distinct()
                .sorted(Comparator.comparing(Enum::name))
                .map(Enum::name)
                .toList();
    }
}
