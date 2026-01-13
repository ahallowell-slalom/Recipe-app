package com.example.fridgeapp.service;

import com.example.fridgeapp.model.Ingredient;
import com.example.fridgeapp.model.Recipe;
import com.example.fridgeapp.model.User;
import com.example.fridgeapp.repository.RecipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RecipeService {

    @Autowired
    private RecipeRepository recipeRepository;

    // Mock recipe suggestions based on ingredients
    public List<Recipe> findRecipes(List<Ingredient> ingredients, String dietaryPreferences) {
        List<Recipe> allRecipes = new ArrayList<>();
        // Mock data - in real app, integrate with AllRecipes API
        Recipe r1 = new Recipe();
        r1.setTitle("Tomato Salad");
        r1.setIngredients(List.of("Tomatoes", "Olive Oil", "Basil"));
        r1.setInstructions("Chop tomatoes, mix with oil and basil.");
        r1.setLink("https://www.allrecipes.com/recipe/tomato-salad/");
        allRecipes.add(r1);

        Recipe r2 = new Recipe();
        r2.setTitle("Grilled Chicken");
        r2.setIngredients(List.of("Chicken", "Spices", "Oil"));
        r2.setInstructions("Season and grill chicken.");
        r2.setLink("https://www.allrecipes.com/recipe/grilled-chicken/");
        allRecipes.add(r2);

        Recipe r3 = new Recipe();
        r3.setTitle("Chicken Stir Fry");
        r3.setIngredients(List.of("Chicken", "Vegetables", "Soy Sauce"));
        r3.setInstructions("Stir fry chicken with vegetables and soy sauce.");
        r3.setLink("https://www.allrecipes.com/recipe/chicken-stir-fry/");
        allRecipes.add(r3);

        Recipe r4 = new Recipe();
        r4.setTitle("Caprese Salad");
        r4.setIngredients(List.of("Tomatoes", "Mozzarella", "Basil", "Olive Oil"));
        r4.setInstructions("Layer tomatoes, mozzarella, basil, drizzle with oil.");
        r4.setLink("https://www.allrecipes.com/recipe/caprese-salad/");
        allRecipes.add(r4);

        // Get user ingredient names in lowercase
        List<String> userIngNames = ingredients.stream().map(i -> i.getName().toLowerCase()).collect(Collectors.toList());

        List<Recipe> matchedRecipes = new ArrayList<>();
        for (Recipe recipe : allRecipes) {
            long matchCount = recipe.getIngredients().stream()
                .map(String::toLowerCase)
                .filter(ing -> userIngNames.stream().anyMatch(userIng -> userIng.contains(ing) || ing.contains(userIng)))
                .count();
            if (matchCount >= 2) {
                matchedRecipes.add(recipe);
            }
        }

        // Filter by dietary preferences (simple mock)
        if (dietaryPreferences != null && dietaryPreferences.contains("vegetarian")) {
            matchedRecipes = matchedRecipes.stream().filter(r -> !r.getIngredients().stream().anyMatch(ing -> ing.toLowerCase().contains("chicken"))).collect(Collectors.toList());
        }
        return matchedRecipes.subList(0, Math.min(matchedRecipes.size(), 3)); // top 3
    }

    public Recipe saveRecipe(Recipe recipe) {
        return recipeRepository.save(recipe);
    }

    public List<Recipe> getSavedRecipes(User user) {
        return recipeRepository.findByUser(user);
    }

    public void deleteRecipe(Long id) {
        recipeRepository.deleteById(id);
    }

    // Generate shopping list for missing ingredients
    public List<String> generateShoppingList(Recipe recipe, List<Ingredient> availableIngredients) {
        List<String> availableNames = availableIngredients.stream().map(Ingredient::getName).collect(Collectors.toList());
        return recipe.getIngredients().stream().filter(ing -> !availableNames.contains(ing)).collect(Collectors.toList());
    }
}