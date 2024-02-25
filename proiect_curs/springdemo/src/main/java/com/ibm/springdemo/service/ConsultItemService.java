package com.ibm.springdemo.service;

import com.ibm.springdemo.domain.Item;
import com.ibm.springdemo.domain.UnknownObjectException;
import com.ibm.springdemo.infra.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ConsultItemService {

    @Autowired
    private ItemRepository repo;

    public Item consult(String itemId) {

        return repo.findById(itemId).orElseThrow(UnknownObjectException::new);
    }
}
