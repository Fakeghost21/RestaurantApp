package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsersSdj extends JpaRepository<Users, String> {
}
