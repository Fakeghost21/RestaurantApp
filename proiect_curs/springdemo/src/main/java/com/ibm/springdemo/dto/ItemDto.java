package com.ibm.springdemo.dto;

import lombok.Builder;

import java.util.List;

@Builder
public class ItemDto {
    public String id;
    public String name;
    public String description;
    public Double price;
    public List<String> ingredientsID;
}
