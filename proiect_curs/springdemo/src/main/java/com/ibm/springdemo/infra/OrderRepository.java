package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.Orders;
import com.ibm.springdemo.domain.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class OrderRepository {

    @Autowired
    private OrderSdj orderSdj;

    public Optional<Orders> findById(String orderId) {
        return orderSdj.findById(orderId);
    }


    public List<Orders> findAll(){
        return orderSdj.findAll();
    }

    public void createOrUpdateOrder(Orders order)
    {
        orderSdj.save(order);
    }

    public void deleteOrder(Orders order) {
        orderSdj.delete(order);
    }
}
