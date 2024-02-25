package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.Item;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class ItemRepository {

    @Autowired
    private ItemSdj Sdj;

    public Optional<Item> findById(String Id) {
        return Sdj.findById(Id);
    }
}
