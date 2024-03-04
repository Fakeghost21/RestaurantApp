package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderSdj extends JpaRepository<Orders, String> {
}
