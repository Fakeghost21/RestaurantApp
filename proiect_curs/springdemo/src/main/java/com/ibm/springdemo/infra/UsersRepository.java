package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UsersRepository {

    @Autowired
    private UsersSdj usersSdj;

    public Optional<Users> findById(String userId) {
        return usersSdj.findById(userId);
    }


}
