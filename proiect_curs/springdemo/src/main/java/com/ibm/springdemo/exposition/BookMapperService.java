package com.ibm.springdemo.exposition;

import com.ibm.springdemo.domain.Author;
import com.ibm.springdemo.domain.Book;
import com.ibm.springdemo.domain.Publisher;
import com.ibm.springdemo.dto.BookDto;
import com.ibm.springdemo.service.ConsultAuthorService;
import com.ibm.springdemo.service.ConsultPublisherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service //@Component
public class BookMapperService {

    @Autowired
    private ConsultAuthorService consultAuthorService;
    @Autowired
    private ConsultPublisherService consultPublisherService;

    public Book mapToDomain(BookDto dto) {
        Publisher publisher = consultPublisherService.consult(dto.publisherId);
        Set<Author> authorSet = CollectionUtils.isEmpty(dto.authorIds) ? new HashSet<>() :
                dto.authorIds.stream()
                        .map(id -> consultAuthorService.consult(id))
                        .collect(Collectors.toSet());
        return Book.builder()
                .id(UUID.randomUUID().toString())
                .isbn(dto.isbn)
                .title(dto.title)
                .authors(authorSet)
                .publisher(publisher)
                .build();

    }
}
