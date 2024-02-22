package com.ibm.springdemo.exposition;

import com.ibm.springdemo.domain.Book;
import com.ibm.springdemo.dto.BookDto;
import com.ibm.springdemo.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/book")
public class BookController {
    @Autowired
    private CreateOrderService createBookService;
    @Autowired
    private ConsultAllBooks consultAllBooks;
    @Autowired
    private ConsultBookService consultBookService;
    @Autowired
    private BookMapperService mapperService;
    @Autowired
    private UpdateOrderService updateBookService;
    @Autowired
    private DeleteOrderService deleteBookService;

    @GetMapping("/ping")
    public String ping() {
        return "Hello world!";
    }

    @PostMapping
    public ResponseEntity<Void> createBook(@RequestBody BookDto dto) {
        Book book = mapperService.mapToDomainForCreate(dto);
        createBookService.createBook(book);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookDto> consultBookById(@PathVariable("id") String bookId) {
        Book book = consultBookService.consult(bookId);
        BookDto dto = mapperService.mapFromDomain(book);
        return ResponseEntity.ok(dto);
    }

    @GetMapping
    public ResponseEntity<List<BookDto>> consultAllBooks(@RequestParam(required = false) String title, @RequestParam String author) {
        List<Book> books = consultAllBooks.consultAll(title, author);
        List<BookDto> dto = books.stream()
                .map(book -> mapperService.mapFromDomain(book))
                .collect(Collectors.toList());
        return ResponseEntity.ok(dto);
    }

    @PutMapping
    public ResponseEntity<Void> updateBook(@RequestBody BookDto dto, @RequestParam String bookId) {
        Book book = mapperService.mapToDomainForUpdate(dto, bookId);
        updateBookService.updateBook(book);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> delete(@RequestParam String bookId) {
        deleteBookService.deleteBookById(bookId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
