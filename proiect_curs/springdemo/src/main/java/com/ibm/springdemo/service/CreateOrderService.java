package com.ibm.springdemo.service;

import com.ibm.springdemo.domain.Orders;
import com.ibm.springdemo.infra.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CreateOrderService {

    @Autowired
    private OrderRepository orderRepository;

    public void createOrder(Orders order) {
        orderRepository.createOrUpdateOrder(order);
    }
}
