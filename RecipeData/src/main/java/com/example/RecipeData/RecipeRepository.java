package com.example.RecipeData;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RecipeRepository extends JpaRepository<Recipe, Long> {
    @Query("SELECT r FROM Recipe r WHERE " +
            "(:cuisine IS NULL OR LOWER(r.cuisine) LIKE LOWER(CONCAT('%', :cuisine, '%'))) AND " +
            "(:title IS NULL OR LOWER(r.title) LIKE LOWER(CONCAT('%', :title, '%'))) AND " +
            "(:totalTime IS NULL OR r.totalTime = :totalTime) AND " +
            "(:rating IS NULL OR r.rating = :rating) AND " +
            "(:calories IS NULL OR r.calories = :calories)")
    Page<Recipe> findByFilters(@Param("cuisine") String cuisine,
            @Param("title") String title,
            @Param("totalTime") Integer totalTime,
            @Param("calories") String calories,
            @Param("rating") Double rating,
            Pageable pageable);

}
