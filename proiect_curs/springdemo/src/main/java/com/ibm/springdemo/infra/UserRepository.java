package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UserRepository {

    @Autowired
    private UserSdj userSdj;



    public Optional<User> findById(String userId) {
        return userSdj.findById(userId);
    }


}
