package com.ibm.springdemo.service;
import com.ibm.springdemo.domain.Book;
import com.ibm.springdemo.infra.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UpdateBookService {

    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private ConsultBookService consultBookService;

    public void updateBook(Book newBookData) {
        Book persistedBook = consultBookService.consult(newBookData.getId());
        persistedBook.setIsbn(newBookData.getIsbn());
        persistedBook.getAuthors().clear();
        persistedBook.setAuthors(newBookData.getAuthors());
        persistedBook.setPublisher(newBookData.getPublisher());
        persistedBook.setTitle(newBookData.getTitle());
        bookRepository.createOrUpdateBook(persistedBook);

    }
}
