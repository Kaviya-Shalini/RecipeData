package com.example.RecipeData;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController

public class RecipeController {
    @Autowired
    private RecipeService recipeService;

    @GetMapping("/api/recipes/search")
    public Page<Recipe> searchRecipes(
            @RequestParam(required = false) String cuisine,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) Integer totalTime,
            @RequestParam(required = false) String calories,
            @RequestParam(required = false) Double rating,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "title") String sortBy,
            @RequestParam(defaultValue = "asc") String order) {

        return recipeService.searchRecipes(cuisine, title, totalTime, calories, rating, page, size, sortBy, order);
    }

    @GetMapping("/api/recipes")
    public Page<Recipe> getAllrecipe(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "title") String sortBy,
            @RequestParam(defaultValue = "asc") String order) {

        return recipeService.getAllrecipe(page, size, sortBy, order);
    }

}
