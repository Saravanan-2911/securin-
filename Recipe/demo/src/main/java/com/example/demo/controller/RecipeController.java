package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;

import com.example.demo.service.RecipeService;
import com.example.demo.model.Recipe;
import com.example.demo.dto.RecipeResponseDTO;

import java.util.*;

@RestController
@RequestMapping("/recipes")
@RequiredArgsConstructor
public class RecipeController {

    private final RecipeService service;

    @PostMapping
    public RecipeResponseDTO createRecipe(@RequestBody Recipe recipe) {
        return service.saveRecipe(recipe);
    }

    @GetMapping("/top")
    public Map<String, List<RecipeResponseDTO>> getTopRecipes(
            @RequestParam(defaultValue = "2") int limit) {

        List<RecipeResponseDTO> topRecipes = service.getTopRecipes(limit);
        Map<String, List<RecipeResponseDTO>> res = new HashMap<>();
        res.put("content", topRecipes);
        return res;
    }
}