package com.ibm.springdemo.service;

import com.ibm.springdemo.domain.Author;
import com.ibm.springdemo.domain.UnknownObjectException;
import com.ibm.springdemo.infra.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static java.util.Objects.isNull;

@Service
public class ConsultAuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    public Author consult(String id) {
        if(isNull(id)){
            throw new UnknownObjectException();
        }

        return authorRepository.findById(id).orElseThrow(UnknownObjectException::new);
    }
}
