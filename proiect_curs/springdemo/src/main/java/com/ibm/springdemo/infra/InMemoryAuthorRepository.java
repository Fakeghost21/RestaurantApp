package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.Author;
import com.ibm.springdemo.domain.AuthorRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

//@Profile("local")
@Repository
@Qualifier("inMemory")
public class InMemoryAuthorRepository implements AuthorRepository {
    @Override
    public Optional<Author> findById(String authorId) {
        return Optional.of(Author.builder().id("mocked").build());
    }

    @Override
    public List<Author> findAll() {
        return List.of(Author.builder().id("mocked").build());
    }
}
