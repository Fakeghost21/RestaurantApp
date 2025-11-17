package com.ibm.springdemo.infra;

import com.ibm.springdemo.domain.Item;
import com.ibm.springdemo.domain.Orders;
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

    public Optional<Orders> findById(String orderId) {
        return orderSdj.findById(orderId);
    }

    public List<Orders> findAll(){return orderSdj.findAll();}

    public void createOrUpdateOrder(Orders order)
    {
        orderSdj.save(order);
    }

    public void deleteOrder(Orders order) {
        orderSdj.delete(order);
    }

    public Double getOrderPrice(String orderId){
        Optional<Orders> order;
        Double price = 0.0;
        if(orderSdj.findById(orderId).isPresent()){
            order = orderSdj.findById(orderId);
            for(Item i:order.get().getItemsID())
            {
                Optional<Item> item = itemSdj.findById(i.getId());
                price += item.get().getPrice();
            }
        }
        return price;
    }
}
