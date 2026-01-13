package com.example.fridgeapp.repository;

import com.example.fridgeapp.model.Ingredient;
import com.example.fridgeapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface IngredientRepository extends JpaRepository<Ingredient, Long> {
    List<Ingredient> findByUser(User user);
}