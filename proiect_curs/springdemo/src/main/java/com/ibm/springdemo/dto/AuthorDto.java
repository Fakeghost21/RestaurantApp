package com.ibm.springdemo.dto;

import com.ibm.springdemo.domain.Author;

public class AuthorDto {

    public String id;
    public String fullName;

    public AuthorDto(Author author) {
        id = author.getId();
        fullName = author.getFirstName() + " " + author.getLastName();
    }
}
