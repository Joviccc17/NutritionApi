package hr.algebra.nutritionapi.repository;

import hr.algebra.nutritionapi.model.DietType;
import hr.algebra.nutritionapi.model.HealthGoal;
import hr.algebra.nutritionapi.model.Meal;
import hr.algebra.nutritionapi.model.MealTime;
import org.springframework.data.jpa.domain.Specification;

public final class MealSpecifications {
    private MealSpecifications() {
    }

    public static Specification<Meal> hasDietType(DietType dietType) {
        return (root, query, cb) -> dietType == null ? null : cb.isMember(dietType, root.get("dietTypes"));
    }

    public static Specification<Meal> hasHealthGoal(HealthGoal healthGoal) {
        return (root, query, cb) -> healthGoal == null ? null : cb.isMember(healthGoal, root.get("healthGoals"));
    }

    public static Specification<Meal> hasMealTime(MealTime mealTime) {
        return (root, query, cb) -> mealTime == null ? null : cb.isMember(mealTime, root.get("mealTimes"));
    }

    public static Specification<Meal> maxCalories(Double maxCalories) {
        return (root, query, cb) -> maxCalories == null ? null : cb.lessThanOrEqualTo(root.get("totalCalories"), maxCalories);
    }

    public static Specification<Meal> minCalories(Double minCalories) {
        return (root, query, cb) -> minCalories == null ? null : cb.greaterThanOrEqualTo(root.get("totalCalories"), minCalories);
    }

    public static Specification<Meal> minProtein(Double minProtein) {
        return (root, query, cb) -> minProtein == null ? null : cb.greaterThanOrEqualTo(root.get("totalProtein"), minProtein);
    }
}
