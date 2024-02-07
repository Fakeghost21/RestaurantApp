package com.ibm.springdemo.service;

import com.ibm.springdemo.domain.Book;
import com.ibm.springdemo.infra.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeleteBookService {

    @Autowired
    private BookRepository repository;
    @Autowired
    private ConsultBookService consultBookService;

    public void deleteBookById(String id){
        Book book = consultBookService.consult(id);
        repository.deleteBook(book);
    }
}
