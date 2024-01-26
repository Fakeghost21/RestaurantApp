package com.ibm.springdemo.dto;

import lombok.Builder;

import java.util.List;

@Builder
public class BookDto {
    public String id;
    public String isbn;
    public String title;
    public List<String> authorIds;
    public String publisherId;

}
