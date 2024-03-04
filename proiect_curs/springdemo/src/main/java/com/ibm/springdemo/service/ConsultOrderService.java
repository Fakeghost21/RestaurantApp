package com.ibm.springdemo.service;

import com.ibm.springdemo.domain.Item;
import com.ibm.springdemo.domain.Orders;
import com.ibm.springdemo.domain.UnknownObjectException;
import com.ibm.springdemo.infra.ItemRepository;
import com.ibm.springdemo.infra.OrderRepository;
import com.ibm.springdemo.infra.UserRepository;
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
    private UserRepository userRepository;

    public Orders consult(String orderId) {
        return orderRepository.findById(orderId).orElseThrow(UnknownObjectException::new);
    }

    public List<Orders> consultAll(String userId) {
        if(userRepository.findById(userId).isEmpty())
            return List.of();
        return orderRepository.findByUser(userRepository.findById(userId).get());
    }



//    public double calculateOrderPrice(List<String> menuItems) {
//        double totalPrice = 0.0;
//        for (String menuItemId : menuItems) {
//            Item item = itemRepository.findById(menuItemId).orElse(null);
//            if (item != null) {
//                totalPrice += item.getItemPrice();
//            }
//        }
//        return totalPrice;
//    }
}
