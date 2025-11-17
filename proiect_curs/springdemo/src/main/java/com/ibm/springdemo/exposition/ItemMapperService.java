package com.ibm.springdemo.exposition;


import com.ibm.springdemo.domain.Ingredient;
import com.ibm.springdemo.domain.Item;
import com.ibm.springdemo.dto.ItemDto;
import com.ibm.springdemo.service.ConsultIngredientService;
import com.ibm.springdemo.service.ConsultItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ItemMapperService {

    @Autowired
    private ConsultIngredientService consultIngredientService;

    @Autowired
    private ConsultItemService itemService;

    public Item mapToDomainForCreate(ItemDto dto) {

        Item item = mapToDomain(dto);
        item.setId(UUID.randomUUID().toString());
        return item;
    }

    public Item mapToDomainForUpdate(ItemDto dto, String itemId) {
        Item item = mapToDomain(dto);
        item.setId(itemId);
        return item;
    }

    private Item mapToDomain(ItemDto dto) {
        return Item.builder()
                .id(dto.id)
                .name(dto.name)
                .description(dto.description)
                .price(dto.price)
                .ingredients(dto.ingredientsID.stream().map(ingredient -> consultIngredientService.consult(ingredient)).collect(Collectors.toList()))
                .build();
    }

    public ItemDto mapFromDomain(Item item) {
        return ItemDto.builder()
                .id(item.getId())
                .name(item.getName())
                .description(item.getDescription())
                .price(item.getPrice())
                .ingredientsID(item.getIngredients().stream().map(Ingredient::getId).collect(Collectors.toList()))
                .build();
    }

}
