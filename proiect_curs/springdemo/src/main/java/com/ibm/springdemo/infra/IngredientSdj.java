package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IngredientSdj extends JpaRepository<Ingredient,String> {
}
