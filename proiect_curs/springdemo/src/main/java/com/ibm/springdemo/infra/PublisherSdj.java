package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.Publisher;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PublisherSdj extends JpaRepository<Publisher, String> {
}
