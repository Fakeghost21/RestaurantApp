package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.Author;
import com.ibm.springdemo.domain.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public class BookRepository {

    @Autowired
    private BookSdj bookSdj;

    public void createOrUpdateBook(Book book) {
        bookSdj.save(book);
    }

    public Optional<Book> findById(String id) {

        return bookSdj.findById(id);
    }

    public List<Book> findAll() {
        return bookSdj.findAll();
    }

    public void deleteBook(Book book) {
       // bookSdj.deleteById(id);
        bookSdj.delete(book);
    }

    public List<Book> findByTitleContaining(String title, Set<Author> authors) {
        return bookSdj.findByTitleContainsAndAuthorsInOrderByTitleAsc(title, authors);
    }
}
