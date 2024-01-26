package com.ibm.springdemo.service;

import com.ibm.springdemo.domain.Book;
import com.ibm.springdemo.dto.BookDto;
import com.ibm.springdemo.infra.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public void createBook(Book book) {
        bookRepository.createBook(book);
    }
}
