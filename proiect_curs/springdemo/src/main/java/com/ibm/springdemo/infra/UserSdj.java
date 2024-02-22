package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserSdj extends JpaRepository<User, String> {
}
