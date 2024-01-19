package com.ibm.springdemo.exposition;

import com.ibm.springdemo.dto.BookDto;
import com.ibm.springdemo.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/book")
public class BookController {
    @Autowired
    private BookService bookService;
    @GetMapping("/ping")
    public String ping() {
        return "Hello world!";
    }

    @PostMapping()
    public BookDto createBook(@RequestBody BookDto book) {
        return bookService.createBook(book);
    }

}
