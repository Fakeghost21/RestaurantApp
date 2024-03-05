package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.Item;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ItemRepository {

    @Autowired
    private ItemSdj itemSdj;

    public Optional<Item> findById(String Id) {
        return itemSdj.findById(Id);
    }

    public void createOrUpdateItem(Item item){
        itemSdj.save(item);
    }

    public Page<Item> findAll(Pageable pageable) {
        return itemSdj.findAll(pageable);
    }

    public void deleteItem(Item item){
        itemSdj.delete(item);
    }


}
