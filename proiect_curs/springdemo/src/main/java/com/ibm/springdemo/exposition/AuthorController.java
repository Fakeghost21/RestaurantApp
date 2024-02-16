package com.ibm.springdemo.exposition;

import com.ibm.springdemo.domain.Author;
import com.ibm.springdemo.dto.AuthorDto;
import com.ibm.springdemo.service.ConsultAuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    @Autowired
    private ConsultAuthorService authorService;
    @GetMapping
    public List<AuthorDto> readAuthors(){
        return authorService.consultAll().stream().map(AuthorDto::new).toList();
    }
}
