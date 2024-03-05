package com.ibm.springdemo.service;

import com.ibm.springdemo.domain.Ingredient;
import com.ibm.springdemo.domain.Item;
import com.ibm.springdemo.domain.Orders;
import com.ibm.springdemo.domain.UnknownObjectException;
import com.ibm.springdemo.dto.ItemDto;
import com.ibm.springdemo.dto.OrderDto;
import com.ibm.springdemo.infra.IngredientRepository;
import com.ibm.springdemo.infra.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Service
public class ConsultIngredientService {

    @Autowired
    private IngredientRepository ingredientRepository;

    public Ingredient consult(String itemId) {
        return ingredientRepository.findById(itemId).orElseThrow(UnknownObjectException::new);
    }


}
