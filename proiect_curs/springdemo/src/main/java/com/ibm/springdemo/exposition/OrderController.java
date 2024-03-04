package com.ibm.springdemo.exposition;

import com.ibm.springdemo.domain.Orders;
import com.ibm.springdemo.dto.OrderDto;
import com.ibm.springdemo.service.ConsultOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    @Autowired
    private ConsultOrderService consultOrderService;

    @Autowired
    private OrderMapperService orderMapperService;

    @GetMapping
    public ResponseEntity<List<OrderDto>> getAllOrders() {
        System.out.println("called \n\n\n\n\n");
        List<Orders> orders = consultOrderService.consultAll();
        List<OrderDto> dtos = orders.stream().map(order -> orderMapperService.mapFromDomain(order)).toList();
        return ResponseEntity.ok(dtos);
    }
}
