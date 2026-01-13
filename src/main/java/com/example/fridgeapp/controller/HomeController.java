package com.example.fridgeapp.controller;

import com.example.fridgeapp.model.Ingredient;
import com.example.fridgeapp.model.User;
import com.example.fridgeapp.service.IngredientService;
import com.example.fridgeapp.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private IngredientService ingredientService;

    @Autowired
    private UserService userService;

    @GetMapping("/home")
    public String home(Model model, @AuthenticationPrincipal UserDetails userDetails) {
        User user = userService.findByUsername(userDetails.getUsername());
        List<Ingredient> ingredients = ingredientService.getIngredientsForUser(user);
        model.addAttribute("ingredients", ingredients);
        model.addAttribute("ingredient", new Ingredient());
        model.addAttribute("username", userDetails.getUsername());
        return "home";
    }

    @PostMapping("/home/add")
    public String addIngredient(@Valid @ModelAttribute("ingredient") Ingredient ingredient,
                                BindingResult result,
                                @AuthenticationPrincipal UserDetails userDetails,
                                Model model) {
        if (result.hasErrors()) {
            User user = userService.findByUsername(userDetails.getUsername());
            List<Ingredient> ingredients = ingredientService.getIngredientsForUser(user);
            model.addAttribute("ingredients", ingredients);
            return "home";
        }
        User user = userService.findByUsername(userDetails.getUsername());
        ingredient.setUser(user);
        ingredientService.saveIngredient(ingredient);
        return "redirect:/home";
    }

    @GetMapping("/home/edit/{id}")
    public String editIngredientForm(@PathVariable Long id, Model model, @AuthenticationPrincipal UserDetails userDetails) {
        Ingredient ingredient = ingredientService.getIngredientById(id);
        if (ingredient == null || !ingredient.getUser().getUsername().equals(userDetails.getUsername())) {
            return "redirect:/home";
        }
        model.addAttribute("ingredient", ingredient);
        return "edit-ingredient";
    }

    @PostMapping("/home/edit/{id}")
    public String editIngredient(@PathVariable Long id,
                                 @Valid @ModelAttribute("ingredient") Ingredient ingredient,
                                 BindingResult result,
                                 @AuthenticationPrincipal UserDetails userDetails) {
        if (result.hasErrors()) {
            return "edit-ingredient";
        }
        Ingredient existing = ingredientService.getIngredientById(id);
        if (existing == null || !existing.getUser().getUsername().equals(userDetails.getUsername())) {
            return "redirect:/home";
        }
        ingredient.setId(id);
        ingredient.setUser(existing.getUser());
        ingredientService.saveIngredient(ingredient);
        return "redirect:/home";
    }

    @PostMapping("/home/delete/{id}")
    public String deleteIngredient(@PathVariable Long id, @AuthenticationPrincipal UserDetails userDetails) {
        Ingredient ingredient = ingredientService.getIngredientById(id);
        if (ingredient != null && ingredient.getUser().getUsername().equals(userDetails.getUsername())) {
            ingredientService.deleteIngredient(id);
        }
        return "redirect:/home";
    }
}