package com.ibm.springdemo.exposition;

import com.ibm.springdemo.domain.Ingredient;
import com.ibm.springdemo.domain.Item;
import com.ibm.springdemo.dto.ItemDto;
import com.ibm.springdemo.service.ConsultIngredientService;
import com.ibm.springdemo.service.ConsultOrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@SpringBootTest
public class ItemMapperServiceTest {
    @Autowired
    ItemMapperService sut;

    @MockBean
    ConsultIngredientService consultIngredientService;

    @MockBean
    ConsultOrderService consultOrderService;

    private ItemDto dto;

    @BeforeEach
    void init() {
        when(consultIngredientService.consult(any())).thenReturn(Ingredient.builder()
                .id("id_chicken")
                .name("ingredient")
                .build());

        dto = ItemDto.builder()
                .id("id")
                .name("beef")
                .description("good beef")
                .price(20.33)
                .ingredientsID(List.of("id_chicken"))
                .build();
    }

    @Test
    void shouldMapToDomain() {
        Item item = sut.mapToDomainForCreate(dto);

        assertNotEquals("id", item.getId());
        assertTrue(item.getIngredients().stream().anyMatch(e -> e.getId().equals("id_chicken")));
    }
}
