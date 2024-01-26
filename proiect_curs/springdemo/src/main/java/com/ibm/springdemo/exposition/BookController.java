package com.ibm.springdemo.exposition;

import com.ibm.springdemo.domain.Book;
import com.ibm.springdemo.dto.BookDto;
import com.ibm.springdemo.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/book")
public class BookController {
    @Autowired
    private BookService bookService;
    @Autowired
    private BookMapperService mapperService;

    @GetMapping("/ping")
    public String ping() {
        return "Hello world!";
    }

    @PostMapping
    public void createBook(@RequestBody BookDto dto) {
        Book book = mapperService.mapToDomain(dto);
        bookService.createBook(book);
    }

}
