package com.ibm.springdemo.service;

import com.ibm.springdemo.domain.Book;
import com.ibm.springdemo.domain.UnknownObjectException;
import com.ibm.springdemo.infra.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ConsultBookService {

    @Autowired
    BookRepository repository;

    public Book consult(String id) {
        Optional<Book> bookOption = repository.findById(id);

        if (bookOption.isPresent()) {
            return bookOption.get();
        }

        throw new UnknownObjectException();
    }
}
