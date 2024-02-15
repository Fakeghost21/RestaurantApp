package com.ibm.springdemo;

import com.ibm.springdemo.domain.Author;
import com.ibm.springdemo.domain.Book;
import com.ibm.springdemo.domain.Publisher;
import com.ibm.springdemo.domain.UnknownObjectException;
import com.ibm.springdemo.dto.BookDto;
import com.ibm.springdemo.exposition.BookMapperService;
import com.ibm.springdemo.service.ConsultAuthorService;
import com.ibm.springdemo.service.ConsultPublisherService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@SpringBootTest
//@ActiveProfiles("test")
public class BookMapperServiceTest {

    @Autowired
    private BookMapperService sut;
    @MockBean
    private ConsultAuthorService consultAuthorService;
    @MockBean
    private ConsultPublisherService consultPublisherService;
    private BookDto dto;

    @BeforeEach
    void init() {
        when(consultPublisherService.consult(any())).thenReturn(Publisher.builder()
                .name("name")
                .id("tes")
                .build());

        when(consultAuthorService.consult(any())).thenReturn(Author.builder()
                .id("test")
                .lastName("lastan")
                .firstName("first")
                .build());

        dto = BookDto.builder()
                .authorIds(List.of("test"))
                .id("id")
                .isbn("isnd")
                .title("tre")
                .publisherId("tes")
                .build();

    }

    @Test
    void shouldMapToDomain() {

        Book book = sut.mapToDomainForCreate(dto);

        assertNotEquals("id", book.getId());
        assertEquals("tes", book.getPublisher().getId());
        assertTrue(book.getAuthors().stream().anyMatch(a -> a.getId().equals("test")));
    }

    @Test
    void shouldThrowUnknownObjectException() {
        when(consultPublisherService.consult(any())).thenThrow(UnknownObjectException.class);
        assertThrows(UnknownObjectException.class, () -> sut.mapToDomainForCreate(dto));
    }

}
