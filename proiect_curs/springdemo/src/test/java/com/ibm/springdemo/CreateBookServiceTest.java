package com.ibm.springdemo;

import com.ibm.springdemo.domain.Author;
import com.ibm.springdemo.domain.Book;
import com.ibm.springdemo.domain.Publisher;
import com.ibm.springdemo.infra.AuthorSdj;
import com.ibm.springdemo.infra.BookSdj;
import com.ibm.springdemo.infra.PublisherSdj;
import com.ibm.springdemo.service.CreateBookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@ActiveProfiles("test")
public class CreateBookServiceTest {

    @Autowired
    private CreateBookService sut;
    @Autowired
    AuthorSdj authorSdj;
    @Autowired
    PublisherSdj publisherSdj;
    @Autowired
    BookSdj bookSdj;
    private Author author;
    private Publisher publisher;

    @BeforeEach
    void init() {
        author = Author.builder()
                .id("id")
                .lastName("lastan")
                .firstName("first")
                .build();

        authorSdj.save(author);

        publisher = Publisher.builder()
                .name("name")
                .id("id")
                .build();

        publisherSdj.save(publisher);
    }

    @Test
    void shouldCreateBook() {
        Book book = Book.builder()
                .authors(Set.of(author))
                .publisher(publisher)
                .title("title")
                .id("test")
                .isbn("test")
                .build();

        sut.createBook(book);
        Optional<Book> insertedBook = bookSdj.findById("test");
        assertTrue(insertedBook.isPresent());
        assertEquals("test", insertedBook.get().getIsbn());
    }
}
