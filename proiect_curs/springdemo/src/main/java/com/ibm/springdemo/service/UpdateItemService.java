package com.ibm.springdemo.service;

import com.ibm.springdemo.domain.Item;
import com.ibm.springdemo.infra.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UpdateItemService {
    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private ConsultItemService consultBookService;

    public void update(Item item) {
        itemRepository.deleteItem(item);
    }

    public void updateItem(Item item) {
        Item persistedItem = consultBookService.consult(item.getId());
        persistedItem.setName(item.getName());
        persistedItem.setDescription(item.getDescription());
        persistedItem.setPrice(item.getPrice());
        persistedItem.setIngredients(item.getIngredients());
        itemRepository.createOrUpdateItem(persistedItem);
    }
}
