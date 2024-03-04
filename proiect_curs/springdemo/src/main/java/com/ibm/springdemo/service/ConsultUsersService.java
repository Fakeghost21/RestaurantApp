package com.ibm.springdemo.service;

import com.ibm.springdemo.domain.UnknownObjectException;
import com.ibm.springdemo.domain.Users;
import com.ibm.springdemo.infra.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ConsultUsersService {

    @Autowired
    private UsersRepository repo;

    public Users consult(String publisherId) {

        return repo.findById(publisherId).orElseThrow(UnknownObjectException::new);
    }
}
