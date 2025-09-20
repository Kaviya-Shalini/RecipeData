package com.example.RecipeData;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.io.InputStream;
import java.io.IOException;
import java.util.*;

@Service
@RequiredArgsConstructor
public class RecipeService {
    @Autowired
    private final RecipeRepository recipeRepository;

    @PostConstruct
    public void loadRecipesFromJson() throws IOException {
        InputStream inputStream = new ClassPathResource("US_recipes_null.json").getInputStream();

        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(inputStream);

        for (JsonNode node : root) {
            Recipe recipe = new Recipe();
            recipe.setContinent(node.path("Contient").asText());
            recipe.setCountryState(node.path("Country_State").asText());
            recipe.setCuisine(node.path("cuisine").asText());
            recipe.setTitle(node.path("title").asText());
            recipe.setUrl(node.path("URL").asText());
            recipe.setRating(node.path("rating").asDouble());
            recipe.setTotalTime(node.path("total_time").asInt());
            recipe.setPrepTime(node.path("prep_time").asInt());
            recipe.setCookTime(node.path("cook_time").asInt(0));
            recipe.setDescription(node.path("description").asText());

            recipe.setIngredients(mapper.writeValueAsString(node.path("ingredients")));
            recipe.setInstructions(mapper.writeValueAsString(node.path("instructions")));

            JsonNode nutrients = node.path("nutrients");
            recipe.setCalories(nutrients.path("calories").asText());
            recipe.setCarbohydrates(nutrients.path("carbohydrateContent").asText());
            recipe.setCholesterol(nutrients.path("cholesterolContent").asText());
            recipe.setFiber(nutrients.path("fiberContent").asText());
            recipe.setProtein(nutrients.path("proteinContent").asText());
            recipe.setSaturatedFat(nutrients.path("saturatedFatContent").asText());
            recipe.setSodium(nutrients.path("sodiumContent").asText());
            recipe.setSugar(nutrients.path("sugarContent").asText());
            recipe.setFat(nutrients.path("fatContent").asText());
            recipe.setUnsaturatedFat(nutrients.path("unsaturatedFatContent").asText());

            recipe.setServes(node.path("serves").asText());

            recipeRepository.save(recipe);
        }
    }

    public Page<Recipe> searchRecipes(String cuisine, String title, Integer totalTime,
            String calories, Double rating,
            int page, int size, String sortBy, String order) {

        Sort sort = order.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return recipeRepository.findByFilters(cuisine, title, totalTime, calories, rating, pageable);
    }

    public Page<Recipe> getAllrecipe(int page, int size, String sortBy, String order) {

        Sort sort = order.equalsIgnoreCase("desc")
                ? Sort.by("rating").ascending()
                : Sort.by("rating").descending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return recipeRepository.findAll(pageable);
    }

}
