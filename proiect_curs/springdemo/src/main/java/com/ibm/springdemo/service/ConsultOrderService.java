package com.ibm.springdemo.service;

import com.ibm.springdemo.domain.Orders;
import com.ibm.springdemo.domain.UnknownObjectException;
import com.ibm.springdemo.infra.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConsultOrderService {


    @Autowired
    private OrderRepository repo;

    public Orders consult(String orderId) {
        return repo.findById(orderId).orElseThrow(UnknownObjectException::new);
    }

    public List<Orders> consultAll() {
        return repo.findAll();
    }
}
