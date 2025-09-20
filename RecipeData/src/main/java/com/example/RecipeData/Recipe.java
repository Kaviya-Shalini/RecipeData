package com.example.RecipeData;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Recipe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String continent;
    private String countryState;
    private String cuisine;
    private String title;
    private String url;
    private double rating;
    private int totalTime;
    private int prepTime;
    private int cookTime;
    @Column(columnDefinition = "TEXT")
    private String description;
    @Column(columnDefinition = "TEXT")
    private String ingredients;
    @Column(columnDefinition = "TEXT")
    private String instructions;

    private String calories;
    private String carbohydrates;
    private String cholesterol;
    private String fiber;
    private String protein;
    private String saturatedFat;
    private String sodium;
    private String sugar;
    private String fat;
    private String unsaturatedFat;
    private String serves;
}
