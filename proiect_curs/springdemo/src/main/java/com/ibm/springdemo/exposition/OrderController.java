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

    @GetMapping("/{userId}")
    public ResponseEntity<List<OrderDto>> getAllOrders(@PathVariable("userId") String userId) {
        System.out.println(userId + " - called user \n\n\n\n\n");
        List<Orders> orders = consultOrderService.consultAll(userId);
        List<OrderDto> dtos = orders.stream().map(order -> orderMapperService.mapFromDomain(order)).toList();
        return ResponseEntity.ok(dtos);
    }

//    @GetMapping("/price")
//    public ResponseEntity<Double> getOrderPrice(@RequestBody String body) {
//
//        //double totalPrice = consultOrderService.calculateOrderPrice(menuItems);
//        //return new ResponseEntity<>(totalPrice, HttpStatus.OK);
//    }

}
