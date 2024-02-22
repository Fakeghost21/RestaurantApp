package com.ibm.springdemo.service;
import com.ibm.springdemo.domain.Order;
import com.ibm.springdemo.infra.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UpdateOrderService {

    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private ConsultOrderService consultOrderService;

    public void updateOrder(Order newOrderData) {
        Order persistedOrder = consultOrderService.consult(newOrderData.getId());
        persistedOrder.setTime(newOrderData.getTime());
        persistedOrder.setUser(newOrderData.getUser());
        persistedOrder.setStatus(newOrderData.getStatus());
        persistedOrder.getItemsID().clear();
        persistedOrder.setItemsID(newOrderData.getItemsID());
        orderRepository.createOrUpdateOrder(persistedOrder);
    }
}
