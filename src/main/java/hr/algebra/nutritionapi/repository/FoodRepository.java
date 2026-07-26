package hr.algebra.nutritionapi.repository;

import hr.algebra.nutritionapi.model.Food;
import hr.algebra.nutritionapi.model.FoodCategory;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodRepository extends JpaRepository<Food, Long> {
    Page<Food> findByNameContainingIgnoreCase(String name, Pageable pageable);

    List<Food> findByCategory(FoodCategory category);
}
