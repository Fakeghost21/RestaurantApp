package com.ibm.springdemo.domain;

public class Book {
    private Long id;
    private Long isbn;
    private String name;
    private String authorName;
    private String publisher;

    public Book() {}
    public Book(Long id, Long isbn, String name, String authorName, String publisher) {
        this.id = id;
        this.isbn = isbn;
        this.name = name;
        this.authorName = authorName;
        this.publisher = publisher;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIsbn() {
        return isbn;
    }

    public void setIsbn(Long isbn) {
        this.isbn = isbn;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
}
