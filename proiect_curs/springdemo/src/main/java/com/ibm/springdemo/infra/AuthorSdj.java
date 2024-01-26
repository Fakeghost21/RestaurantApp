package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorSdj extends JpaRepository<Author, String> {
}
