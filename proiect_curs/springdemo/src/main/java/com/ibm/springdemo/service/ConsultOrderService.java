package com.ibm.springdemo.service;

import com.ibm.springdemo.domain.Item;
import com.ibm.springdemo.domain.Orders;
import com.ibm.springdemo.domain.UnknownObjectException;
import com.ibm.springdemo.infra.ItemRepository;
import com.ibm.springdemo.infra.OrderRepository;
import com.ibm.springdemo.infra.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConsultOrderService {


    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private UsersRepository userRepository;

    public Orders consult(String orderId) {
        return orderRepository.findById(orderId).orElseThrow(UnknownObjectException::new);
    }

    public List<Orders> consultAll() {
        return orderRepository.findAll();
    }

    public double calculateOrderPrice(String orderId) {
        if(orderRepository.findById(orderId).isEmpty())
            return 0;

        Orders orders = orderRepository.findById(orderId).get();
        double totalPrice = 0.0;
        for (Item item : orders.getItemsID()) {
            if (item != null) {
                totalPrice += item.getPrice();
            }
        }
        return totalPrice;
    }
}
