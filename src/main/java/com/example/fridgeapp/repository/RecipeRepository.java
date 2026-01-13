package com.example.fridgeapp.repository;

import com.example.fridgeapp.model.Recipe;
import com.example.fridgeapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RecipeRepository extends JpaRepository<Recipe, Long> {
    List<Recipe> findByUser(User user);
}