package com.ibm.springdemo.service;
import com.ibm.springdemo.domain.Orders;
import com.ibm.springdemo.infra.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UpdateOrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ConsultOrderService consultOrderService;

    public void updateOrder(Orders newOrderData) {
        Orders persistedOrder = consultOrderService.consult(newOrderData.getId());
        persistedOrder.setTime(newOrderData.getTime());
        persistedOrder.setUsers(newOrderData.getUsers());
        persistedOrder.setStatus(newOrderData.getStatus());
        orderRepository.createOrUpdateOrder(persistedOrder);
    }
}
