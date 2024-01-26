package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.Book;
import com.ibm.springdemo.dto.BookDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class BookRepository {

    @Autowired
    private BookSdj bookSdj;

    public void createBook(Book book) {
        bookSdj.save(book);
    }
}
