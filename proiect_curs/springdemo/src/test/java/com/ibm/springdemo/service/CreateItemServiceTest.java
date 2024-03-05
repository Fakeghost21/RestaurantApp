package com.ibm.springdemo.service;

import com.ibm.springdemo.domain.Ingredient;
import com.ibm.springdemo.domain.Item;
import com.ibm.springdemo.infra.IngredientSdj;
import com.ibm.springdemo.infra.ItemSdj;
import com.ibm.springdemo.infra.OrderSdj;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@ActiveProfiles("test")
public class CreateItemServiceTest {

    @Autowired
    private CreateItemService createItemService;
    @Autowired
    private ItemSdj itemSdj;
    @Autowired
    private IngredientSdj ingredientSdj;

    private Item item;
    private Ingredient ingredient;

    @BeforeEach
    void init() {
        ingredient = Ingredient.builder()
                .id("id")
                .name("ingredient")
                .expiration(LocalDate.now())
                .build();

        ingredientSdj.save(ingredient);
    }

    @Test
    public void shouldCreateItem() {

        Item item = Item.builder()
                .id("id")
                .name("preparat")
                .description("a vary good item")
                .price(55.66)
                .ingredients(List.of(ingredient))
                .build();

        createItemService.create(item);
        Optional<Item> insertedItem = itemSdj.findById("id");
        assertTrue(insertedItem.isPresent());
        assertEquals("id", insertedItem.get().getId());
    }
}