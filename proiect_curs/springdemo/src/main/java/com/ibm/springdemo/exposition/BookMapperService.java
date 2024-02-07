package com.ibm.springdemo.exposition;

import com.ibm.springdemo.domain.Book;
import com.ibm.springdemo.dto.BookDto;
import com.ibm.springdemo.service.ConsultAuthorService;
import com.ibm.springdemo.service.ConsultPublisherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class BookMapperService {

    @Autowired
    private ConsultAuthorService authorService;
    @Autowired
    private ConsultPublisherService publisherService;

    public Book mapToDomainForCreate(BookDto dto) {

        Book book = mapToDomain(dto);
        book.setId(UUID.randomUUID().toString());
        return book;

    }

    public Book mapToDomainForUpdate(BookDto dto, String bookId) {

        Book book = mapToDomain(dto);
        book.setId(bookId);
        return book;

    }

    private Book mapToDomain(BookDto dto) {

        return Book.builder()
                .isbn(dto.isbn)
                .title(dto.title)
                .authors(dto.authorIds.stream().map(author -> authorService.consult(author)).collect(Collectors.toSet()))
                .publisher(publisherService.consult(dto.publisherId))
                .build();

    }

    public BookDto mapFromDomain(Book book) {
        return BookDto.builder()
                .id(book.getId())
                .authorIds(book.getAuthors().stream().map(author -> author.getFirstName() + " " + author.getLastName()).collect(Collectors.toList()))
                .isbn(book.getIsbn())
                .publisherId(book.getPublisher().getName())
                .title(book.getTitle())
                .build();
    }
}
