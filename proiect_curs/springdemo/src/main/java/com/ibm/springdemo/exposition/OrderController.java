package com.ibm.springdemo.exposition;

import com.ibm.springdemo.domain.Orders;
import com.ibm.springdemo.dto.OrderDto;
import com.ibm.springdemo.infra.Constants;
import com.ibm.springdemo.service.ConsultItemService;
import com.ibm.springdemo.service.ConsultOrderService;
import com.ibm.springdemo.service.CreateOrderService;
import com.ibm.springdemo.service.DeleteOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    @Autowired
    private ConsultOrderService orderService;

    @Autowired
    private OrderMapperService mapperService;

    @Autowired
    private CreateOrderService createOrderService;

    @Autowired
    private DeleteOrderService deleteOrderService;

    @Autowired
    private ConsultItemService consultItemService;

    @GetMapping
    public List<OrderDto> readOrders() {
        return orderService.consultAll().stream()
                .map(e -> mapperService.mapFromDomain(e)).toList();
    }

    @PostMapping
    public ResponseEntity<Void> createBook(@RequestBody OrderDto dto) {

        if (Constants.isConstant(dto.status)) {
            try {
                dto.itemsID.stream().map(e -> consultItemService.consult(e));
                Orders order = mapperService.mapToDomainForCreate(dto);
                createOrderService.createOrder(order);
                return ResponseEntity.status(HttpStatus.CREATED).build();
            } catch (Exception e) {
                return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).build();
            }
        }
        Orders order = mapperService.mapToDomainForCreate(dto);
        createOrderService.createOrder(order);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/price")
    public ResponseEntity<Double> getOrderPrice(@RequestParam String orderId) {
        try {
            orderService.consult(orderId);
            double totalPrice = orderService.getPrice(orderId);
            return new ResponseEntity<>(totalPrice, HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

    }

    @DeleteMapping("/{orderId}")
    public ResponseEntity<Void> deleteOrder(@PathVariable String orderId) {
        try {
            deleteOrderService.deleteBookById(orderId);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
