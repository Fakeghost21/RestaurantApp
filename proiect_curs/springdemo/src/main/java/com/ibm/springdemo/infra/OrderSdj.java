package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderSdj extends JpaRepository<Order, String> {
}
