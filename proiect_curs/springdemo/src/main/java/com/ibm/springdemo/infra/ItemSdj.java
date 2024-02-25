package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemSdj extends JpaRepository<Item, String> {
}
