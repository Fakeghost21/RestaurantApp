package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface BookSdj extends JpaRepository<Book, String> {

    Optional<Book> findByTitle(String title);
//    Optional<Book> findByDateBetween(LocalDateTime start, LocalDateTime end);
}
