package com.ibm.springdemo.dto;

import com.ibm.springdemo.domain.Item;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

@Builder
public class OrderDto {
    public String id;
    public LocalDateTime time;
    public String status;
    public Double price;
    public List<String> itemsID;
    public String userId;

    public OrderDto(String id, LocalDateTime time, String status, List<String> itemsID, String userId) {
        this.id = id;
        this.time = time;
        this.status = status;
        this.itemsID = itemsID;
        this.userId = userId;
    }
}
