package com.ibm.springdemo.service;

import com.ibm.springdemo.domain.Item;
import com.ibm.springdemo.domain.UnknownObjectException;
import com.ibm.springdemo.infra.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConsultItemService {

    @Autowired
    private ItemRepository itemRepository;

    public Item consult(String itemId) {
        return itemRepository.findById(itemId).orElseThrow(UnknownObjectException::new);
    }

    public List<Item> consultAll() {
        return itemRepository.findAll();
    }
}
