package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.Orders;
import com.ibm.springdemo.domain.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderSdj extends JpaRepository<Orders, String> {

    List<Orders> findByUsers(Users users);

}
