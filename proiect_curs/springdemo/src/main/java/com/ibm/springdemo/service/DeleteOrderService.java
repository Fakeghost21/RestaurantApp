package com.ibm.springdemo.service;
import com.ibm.springdemo.domain.Order;
import com.ibm.springdemo.infra.BookRepository;
import com.ibm.springdemo.infra.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeleteOrderService {

    @Autowired
    private OrderRepository repository;
    @Autowired
    private ConsultOrderService consultOrderService;

    public void deleteBookById(String id){
        Order order = consultOrderService.consult(id);
        repository.deleteOrder(order);
    }
}
