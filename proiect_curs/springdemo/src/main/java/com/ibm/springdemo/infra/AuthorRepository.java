package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.Author;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class AuthorRepository {

    @Autowired
    private AuthorSdj authorSdj;

    public Optional<Author> findById(String authorId) {
        return authorSdj.findById(authorId);
    }
}
