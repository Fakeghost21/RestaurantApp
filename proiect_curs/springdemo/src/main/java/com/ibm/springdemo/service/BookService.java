package com.ibm.springdemo.service;

import com.ibm.springdemo.domain.Book;
import com.ibm.springdemo.dto.BookDto;
import com.ibm.springdemo.infra.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;
    public BookDto createBook(BookDto book) {
//        if(book == null || book.getAuthorName() == null) {
//            return null;
//        }
        Book response = bookRepository.createBook(new Book(book.getId(), book.getIsbn(), book.getName(), book.getAuthorName(), book.getPublisher()));
        return new BookDto(response.getId(), response.getIsbn(), response.getName(), response.getAuthorName(), response.getPublisher());
    }
}
