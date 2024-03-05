package com.ibm.springdemo.dto;

import com.ibm.springdemo.domain.Item;
import com.ibm.springdemo.domain.Order;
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
}
