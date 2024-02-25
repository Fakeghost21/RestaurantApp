package com.ibm.springdemo.service;

import com.ibm.springdemo.domain.Order;
import com.ibm.springdemo.domain.UnknownObjectException;
import com.ibm.springdemo.infra.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ConsultOrderService {


    @Autowired
    private OrderRepository repo;

    public Order consult(String orderId) {

        return repo.findById(orderId).orElseThrow(UnknownObjectException::new);
    }
}
