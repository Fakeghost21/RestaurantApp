package com.ibm.springdemo.domain;

import java.util.List;
import java.util.Optional;

public interface AuthorRepository {
    Optional<Author> findById(String authorId);

    List<Author> findAll();
}
