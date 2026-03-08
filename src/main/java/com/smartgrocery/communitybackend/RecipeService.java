package com.smartgrocery.communitybackend;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeService {

    private final RecipeRepository recipeRepository;

    public RecipeService(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    public List<Recipe> getAllRecipes() {
        return recipeRepository.findAll();
    }

    public Recipe saveRecipe(Recipe recipe) {
        recipe.setLikes(0);
        return recipeRepository.save(recipe);
    }

    public Recipe likeRecipe(Long id) {
        Recipe recipe = recipeRepository.findById(id).orElseThrow(() -> new RuntimeException("Recipe not found with id" + id));
        recipe.setLikes(recipe.getLikes() + 1);
        return recipeRepository.save(recipe);
    }
}

//https://github.com/JacksonD115/Springboot-Java