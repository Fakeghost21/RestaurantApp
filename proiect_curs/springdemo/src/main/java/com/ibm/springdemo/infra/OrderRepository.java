package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class OrderRepository {

    @Autowired
    private OrderSdj orderSdj;

    public Optional<Order> findById(String orderId) {
        return orderSdj.findById(orderId);
    }

    public List<Order> findAll(){
        return orderSdj.findAll();
    }

    public void createOrUpdateOrder(Order order)
    {
        orderSdj.save(order);
    }

    public void deleteOrder(Order order) {
        orderSdj.delete(order);
    }
}
