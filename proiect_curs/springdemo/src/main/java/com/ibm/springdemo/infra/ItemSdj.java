package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.Item;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemSdj extends JpaRepository<Item, String> {
    Page<Item> findAll(Pageable pageable);

}
