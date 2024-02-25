package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.Ingredient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class IngredientRepository {
    @Autowired
    private IngredientSdj ingredientSdj;

    public Optional<Ingredient> findById(String ingredientId) {
        return ingredientSdj.findById(ingredientId);
    }
}
