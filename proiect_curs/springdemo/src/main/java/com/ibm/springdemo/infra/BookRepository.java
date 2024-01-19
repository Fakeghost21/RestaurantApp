package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.Book;
import com.ibm.springdemo.dto.BookDto;
import org.springframework.stereotype.Repository;

@Repository
public class BookRepository {

    public Book createBook(Book book) {
        return book;
    }
}
