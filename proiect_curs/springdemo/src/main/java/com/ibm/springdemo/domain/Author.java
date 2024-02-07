package com.ibm.springdemo.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Set;

@Entity
@Table(name = "AUTHOR")
@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Author {

    @Id
    @Column(name = "AUTHOR_ID")
    private String id;

    @Column(name = "FIRST_NAME")
    private String firstName;

    @Column(name = "LAST_NAME")
    private String lastName;

//    @ManyToMany
//    @JoinTable(name = "BOOKS_AUTHORS", joinColumns = @JoinColumn(name = "AUTHOR_ID"), inverseJoinColumns = @JoinColumn(name = "BOOK_ID"))
//    private Set<Book> books;

}