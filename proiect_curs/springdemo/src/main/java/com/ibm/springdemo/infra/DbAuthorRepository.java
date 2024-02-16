package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.Author;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import com.ibm.springdemo.domain.AuthorRepository;

import java.util.List;
import java.util.Optional;

@Repository
//@Profile("default")
@Primary
public class DbAuthorRepository implements AuthorRepository {

    @Autowired
    private AuthorSdj authorSdj;

    public Optional<Author> findById(String authorId) {
        return authorSdj.findById(authorId);
    }

    @Override
    public List<Author> findAll() {
        return authorSdj.findAll();
    }
}
