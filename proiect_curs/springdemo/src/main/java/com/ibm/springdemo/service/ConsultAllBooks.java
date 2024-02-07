package com.ibm.springdemo.service;

import com.ibm.springdemo.domain.Author;
import com.ibm.springdemo.domain.Book;
import com.ibm.springdemo.infra.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.List;
import java.util.Set;

@Service
public class ConsultAllBooks {

    @Autowired
    private BookRepository repository;
    @Autowired
    private ConsultAuthorService consultAuthorService;

    public List<Book> consultAll(String title, String author){
        if(ObjectUtils.isEmpty(title))
        {
            return repository.findAll();
        }
        Set<Author> authors = Set.of(consultAuthorService.consult(author));
        return repository.findByTitleContaining(title, authors);
    }
}
