package com.smartgrocery.communitybackend;

import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;

@RestController
@RequestMapping("/recipes")
@CrossOrigin(origins = "*")
public class RecipeController {

    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @GetMapping
    public List<Recipe> getAllRecipes() {
        return recipeService.getAllRecipes();
    }

    @PostMapping
    public Recipe addRecipe(@RequestBody Recipe recipe) {
        return recipeService.saveRecipe(recipe);
    }

    @PostMapping("/{id}/like")
    public Recipe likeRecipe(@PathVariable Long id) {
        return recipeService.likeRecipe(id);
    }

    @GetMapping("/top")
    public List<Recipe> getTopRecipes() {
        return recipeService.getAllRecipes()
        .stream()
        .sorted(Comparator.comparingInt(Recipe::getLikes).reversed())
        .toList();
    }
}