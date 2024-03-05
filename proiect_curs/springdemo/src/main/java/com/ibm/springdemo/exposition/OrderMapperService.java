package com.ibm.springdemo.exposition;

import com.ibm.springdemo.domain.Item;
import com.ibm.springdemo.domain.Order;
import com.ibm.springdemo.dto.OrderDto;
import com.ibm.springdemo.service.ConsultItemService;
import com.ibm.springdemo.service.ConsultOrderService;
import com.ibm.springdemo.service.ConsultUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class OrderMapperService {

    @Autowired
    private ConsultUserService userService;
    @Autowired
    private ConsultOrderService publisherService;

    @Autowired
    private ConsultItemService itemService;

    @Autowired
    private ConsultOrderService orderService;

    public Order mapToDomainForCreate(OrderDto dto) {

        Order order = mapToDomain(dto);
        order.setId(UUID.randomUUID().toString());
        return order;

    }

    public Order mapToDomainForUpdate(OrderDto dto, String orderId) {

        Order order = mapToDomain(dto);
        order.setId(orderId);
        return order;

    }

    private Order mapToDomain(OrderDto dto) {

        return Order.builder()
                .time(dto.time)
                .status(dto.status)
                .item(dto.itemsID.stream().map(e -> itemService.consult(e)).toList())
                .user(userService.consult(dto.userId))
                .build();

    }

    public OrderDto mapFromDomain(Order order) {
        return OrderDto.builder()
                .id(order.getId())
                .time(order.getTime())
                .status(order.getStatus())
                .price(orderService.getPrice(order.getId()))
                .itemsID(order.getItem().stream().map(e -> e.getId()).collect(Collectors.toList()))
                .userId(order.getUser().getId())
                .build();
    }
}
