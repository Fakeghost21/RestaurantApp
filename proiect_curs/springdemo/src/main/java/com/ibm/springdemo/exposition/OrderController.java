package com.ibm.springdemo.exposition;

import com.ibm.springdemo.domain.Orders;
import com.ibm.springdemo.dto.OrderDto;
import com.ibm.springdemo.service.ConsultOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    @Autowired
    private ConsultOrderService consultOrderService;

    @Autowired
    private OrderMapperService orderMapperService;

    @GetMapping("/all")
    public ResponseEntity<List<OrderDto>> getAllOrders() {
        List<Orders> orders = consultOrderService.consultAll();
        List<OrderDto> dtos = orders.stream().map(order -> orderMapperService.mapFromDomain(order)).toList();
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/price")
    public ResponseEntity<Double> getOrderPrice(@RequestParam String orderId) {
        double totalPrice = consultOrderService.calculateOrderPrice(orderId);
        return new ResponseEntity<>(totalPrice, HttpStatus.OK);
    }

}
