package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.Publisher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class PublisherRepository {

    @Autowired
    private PublisherSdj publisherSdj;
    public Optional<Publisher> findById(String publisherId) {
        return publisherSdj.findById(publisherId);
    }
}
