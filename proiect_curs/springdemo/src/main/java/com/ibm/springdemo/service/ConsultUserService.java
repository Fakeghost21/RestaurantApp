package com.ibm.springdemo.service;

import com.ibm.springdemo.domain.UnknownObjectException;
import com.ibm.springdemo.domain.User;
import com.ibm.springdemo.infra.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ConsultUserService {

    @Autowired
    private UserRepository repo;
    public User consult(String publisherId) {

        return repo.findById(publisherId).orElseThrow(UnknownObjectException::new);
    }
}
