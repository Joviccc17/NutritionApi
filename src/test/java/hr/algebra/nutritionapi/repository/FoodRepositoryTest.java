package hr.algebra.nutritionapi.repository;

import static org.assertj.core.api.Assertions.assertThat;

import hr.algebra.nutritionapi.model.Food;
import hr.algebra.nutritionapi.model.FoodCategory;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.data.domain.PageRequest;

@DataJpaTest
class FoodRepositoryTest {
    @Autowired
    private FoodRepository foodRepository;

    @Test
    void findByNameContainingIgnoreCase_matchesPartialCaseInsensitive() {
        foodRepository.save(Food.builder()
                .name("Jabuka")
                .category(FoodCategory.FRUIT)
                .caloriesPer100g(52)
                .proteinPer100g(0.3)
                .carbsPer100g(14)
                .fatPer100g(0.2)
                .fiberPer100g(2.4)
                .build());
        foodRepository.save(Food.builder()
                .name("Banana")
                .category(FoodCategory.FRUIT)
                .caloriesPer100g(89)
                .proteinPer100g(1.1)
                .carbsPer100g(23)
                .fatPer100g(0.3)
                .fiberPer100g(2.6)
                .build());

        var result = foodRepository.findByNameContainingIgnoreCase("jab", PageRequest.of(0, 10));

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getContent().get(0).getName()).isEqualTo("Jabuka");
    }

    @Test
    void findByCategory_returnsOnlyMatchingCategory() {
        foodRepository.save(Food.builder()
                .name("Mrkva")
                .category(FoodCategory.VEGETABLE)
                .caloriesPer100g(41)
                .proteinPer100g(0.9)
                .carbsPer100g(10)
                .fatPer100g(0.2)
                .fiberPer100g(2.8)
                .build());
        foodRepository.save(Food.builder()
                .name("Losos pečen")
                .category(FoodCategory.PROTEIN_FOOD)
                .caloriesPer100g(208)
                .proteinPer100g(20)
                .carbsPer100g(0)
                .fatPer100g(13)
                .fiberPer100g(0)
                .build());

        var result = foodRepository.findByCategory(FoodCategory.VEGETABLE);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Mrkva");
    }
}
