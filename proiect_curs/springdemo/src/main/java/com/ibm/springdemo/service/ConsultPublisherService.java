package com.ibm.springdemo.service;

import com.ibm.springdemo.domain.Publisher;
import com.ibm.springdemo.domain.UnknownObjectException;
import com.ibm.springdemo.infra.PublisherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ConsultPublisherService {

    @Autowired
    private PublisherRepository repo;
    public Publisher consult(String publisherId) {

        return repo.findById(publisherId).orElseThrow(UnknownObjectException::new);
    }
}
