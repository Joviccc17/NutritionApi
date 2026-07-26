package hr.algebra.nutritionapi.repository;

import static org.assertj.core.api.Assertions.assertThat;

import hr.algebra.nutritionapi.model.DietType;
import hr.algebra.nutritionapi.model.HealthGoal;
import hr.algebra.nutritionapi.model.Ingredient;
import hr.algebra.nutritionapi.model.Meal;
import hr.algebra.nutritionapi.model.MealTime;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;

@DataJpaTest
class MealRepositorySpecificationTest {
    @Autowired
    private MealRepository mealRepository;

    @BeforeEach
    void setUp() {
        mealRepository.save(Meal.builder()
                .name("Vegetarijanski doručak")
                .description("d")
                .instructions("i")
                .totalCalories(350)
                .totalProtein(15)
                .totalCarbs(40)
                .totalFat(10)
                .mealTimes(Set.of(MealTime.BREAKFAST))
                .dietTypes(Set.of(DietType.VEGETARIAN))
                .healthGoals(Set.of(HealthGoal.WEIGHT_LOSS))
                .ingredients(List.of(new Ingredient("Jaja", 100)))
                .build());
        mealRepository.save(Meal.builder()
                .name("Veliki ručak za dobitak mase")
                .description("d")
                .instructions("i")
                .totalCalories(800)
                .totalProtein(45)
                .totalCarbs(70)
                .totalFat(30)
                .mealTimes(Set.of(MealTime.LUNCH))
                .dietTypes(Set.of(DietType.BALANCED))
                .healthGoals(Set.of(HealthGoal.WEIGHT_GAIN))
                .ingredients(List.of(new Ingredient("Goveđi odrezak", 200)))
                .build());
    }

    @Test
    void filterByMealTimeAndMaxCalories_returnsOnlyMatching() {
        Specification<Meal> spec = Specification
                .where(MealSpecifications.hasMealTime(MealTime.BREAKFAST))
                .and(MealSpecifications.maxCalories(400.0));

        List<Meal> result = mealRepository.findAll(spec, PageRequest.of(0, 10, Sort.by("totalCalories"))).getContent();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Vegetarijanski doručak");
    }

    @Test
    void filterByHealthGoal_returnsOnlyMatching() {
        Specification<Meal> spec = Specification.where(MealSpecifications.hasHealthGoal(HealthGoal.WEIGHT_GAIN));

        List<Meal> result = mealRepository.findAll(spec, PageRequest.of(0, 10, Sort.by("totalCalories"))).getContent();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Veliki ručak za dobitak mase");
    }

    @Test
    void noFilters_returnsAll() {
        Specification<Meal> spec = Specification
                .where(MealSpecifications.hasDietType(null))
                .and(MealSpecifications.hasHealthGoal(null))
                .and(MealSpecifications.hasMealTime(null))
                .and(MealSpecifications.maxCalories(null))
                .and(MealSpecifications.minProtein(null));

        List<Meal> result = mealRepository.findAll(spec, PageRequest.of(0, 10, Sort.by("totalCalories"))).getContent();

        assertThat(result).hasSize(2);
    }
}
