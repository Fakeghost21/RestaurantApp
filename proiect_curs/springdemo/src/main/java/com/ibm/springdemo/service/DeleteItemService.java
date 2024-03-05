package com.ibm.springdemo.service;

import com.ibm.springdemo.domain.Item;
import com.ibm.springdemo.infra.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeleteItemService {
    @Autowired
    private ItemRepository itemRepository;


    public void delete(Item item) {
        itemRepository.deleteItem(item);
    }
}
