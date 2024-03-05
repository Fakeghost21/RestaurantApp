package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.Item;
import com.ibm.springdemo.domain.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class OrderRepository {

    @Autowired
    private OrderSdj orderSdj;

    @Autowired
    private ItemSdj itemSdj;

    public Optional<Order> findById(String orderId) {
        return orderSdj.findById(orderId);
    }

    public List<Order> findAll(){return orderSdj.findAll();}

    public void createOrUpdateOrder(Order order)
    {
        orderSdj.save(order);
    }

    public void deleteOrder(Order order) {
        orderSdj.delete(order);
    }

    public Double getOrderPrice(String orderId){
        Optional<Order> order;
        Double price = 0.0;
        if(orderSdj.findById(orderId).isPresent()){
            order = orderSdj.findById(orderId);
            for(Item i:order.get().getItem())
            {
                Optional<Item> item = itemSdj.findById(i.getId());
                price += item.get().getPrice();
            }
        }
        return price;
    }
}
