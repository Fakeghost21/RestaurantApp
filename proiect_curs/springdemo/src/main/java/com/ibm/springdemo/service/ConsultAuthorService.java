package com.ibm.springdemo.service;

import com.ibm.springdemo.domain.Author;
import com.ibm.springdemo.domain.UnknownObjectException;
import com.ibm.springdemo.infra.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ConsultAuthorService {


    @Autowired
    private AuthorRepository repo;

    public Author consult(String authorId) {

        return repo.findById(authorId).orElseThrow(UnknownObjectException::new);
    }
}
