package com.ibm.springdemo.service;

import com.ibm.springdemo.domain.Author;
import com.ibm.springdemo.domain.AuthorRepository;
import com.ibm.springdemo.domain.UnknownObjectException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConsultAuthorService {


    @Autowired
    @Qualifier("inMemory")
    private AuthorRepository repo;

    public Author consult(String authorId) {

        return repo.findById(authorId).orElseThrow(UnknownObjectException::new);
    }

    public List<Author> consultAll() {

       return repo.findAll();
    }
}
