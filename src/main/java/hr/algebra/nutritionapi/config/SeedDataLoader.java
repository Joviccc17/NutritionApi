package hr.algebra.nutritionapi.config;

import hr.algebra.nutritionapi.model.DietType;
import hr.algebra.nutritionapi.model.Food;
import hr.algebra.nutritionapi.model.FoodCategory;
import hr.algebra.nutritionapi.model.HealthGoal;
import hr.algebra.nutritionapi.model.Ingredient;
import hr.algebra.nutritionapi.model.Meal;
import hr.algebra.nutritionapi.model.MealTime;
import hr.algebra.nutritionapi.repository.FoodRepository;
import hr.algebra.nutritionapi.repository.MealRepository;
import java.io.InputStream;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class SeedDataLoader implements CommandLineRunner {
    private static final Logger log = LoggerFactory.getLogger(SeedDataLoader.class);

    private final FoodRepository foodRepository;
    private final MealRepository mealRepository;
    private final ObjectMapper objectMapper;

    public SeedDataLoader(FoodRepository foodRepository, MealRepository mealRepository, ObjectMapper objectMapper) {
        this.foodRepository = foodRepository;
        this.mealRepository = mealRepository;
        this.objectMapper = objectMapper;
    }

    @Override
    public void run(String... args) throws Exception {
        seedFoods();
        seedMeals();
    }

    private void seedFoods() throws Exception {
        if (foodRepository.count() > 0) {
            log.info("Foods already seeded, skipping.");
            return;
        }

        try (InputStream in = new ClassPathResource("seed/foods.json").getInputStream()) {
            List<SeedFood> seedFoods = objectMapper.readValue(in, objectMapper.getTypeFactory()
                    .constructCollectionType(List.class, SeedFood.class));

            List<Food> foods = seedFoods.stream().map(this::toFood).toList();
            foodRepository.saveAll(foods);
            log.info("Seeded {} foods from seed/foods.json", foods.size());
        }
    }

    private void seedMeals() throws Exception {
        if (mealRepository.count() > 0) {
            log.info("Meals already seeded, skipping.");
            return;
        }

        try (InputStream in = new ClassPathResource("seed/meals.json").getInputStream()) {
            List<SeedMeal> seedMeals = objectMapper.readValue(in, objectMapper.getTypeFactory()
                    .constructCollectionType(List.class, SeedMeal.class));

            List<Meal> meals = seedMeals.stream().map(this::toMeal).toList();
            mealRepository.saveAll(meals);
            log.info("Seeded {} meals from seed/meals.json", meals.size());
        }
    }

    private Food toFood(SeedFood seed) {
        return Food.builder()
                .name(seed.name())
                .category(FoodCategory.valueOf(seed.category()))
                .caloriesPer100g(seed.caloriesPer100g())
                .proteinPer100g(seed.proteinPer100g())
                .carbsPer100g(seed.carbsPer100g())
                .fatPer100g(seed.fatPer100g())
                .fiberPer100g(seed.fiberPer100g())
                .servingSizeG(seed.servingSizeG())
                .usdaId(seed.usdaId())
                .build();
    }

    private Meal toMeal(SeedMeal seed) {
        return Meal.builder()
                .name(seed.name())
                .description(seed.description())
                .instructions(seed.instructions())
                .totalCalories(seed.totalCalories())
                .totalProtein(seed.totalProtein())
                .totalCarbs(seed.totalCarbs())
                .totalFat(seed.totalFat())
                .mealTimes(toEnumSet(seed.mealTimes(), MealTime::valueOf))
                .dietTypes(toEnumSet(seed.dietTypes(), DietType::valueOf))
                .healthGoals(toEnumSet(seed.healthGoals(), HealthGoal::valueOf))
                .ingredients(seed.ingredients().stream()
                        .map(i -> new Ingredient(i.name(), i.quantityG()))
                        .toList())
                .build();
    }

    private <E> Set<E> toEnumSet(List<String> values, java.util.function.Function<String, E> parser) {
        return values.stream().map(parser).collect(Collectors.toSet());
    }

    private record SeedFood(
            String name,
            String category,
            double caloriesPer100g,
            double proteinPer100g,
            double carbsPer100g,
            double fatPer100g,
            double fiberPer100g,
            Double servingSizeG,
            String usdaId
    ) {
    }

    private record SeedMeal(
            String name,
            String description,
            String instructions,
            double totalCalories,
            double totalProtein,
            double totalCarbs,
            double totalFat,
            List<String> mealTimes,
            List<String> dietTypes,
            List<String> healthGoals,
            List<SeedIngredient> ingredients
    ) {
    }

    private record SeedIngredient(
            String name,
            double quantityG
    ) {
    }
}
