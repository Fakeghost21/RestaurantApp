package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.Author;
import com.ibm.springdemo.domain.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Set;

public interface BookSdj extends JpaRepository<Book, String> {

    List<Book> findByTitleContainsAndAuthorsInOrderByTitleAsc(String title, Set<Author> authors);
}
