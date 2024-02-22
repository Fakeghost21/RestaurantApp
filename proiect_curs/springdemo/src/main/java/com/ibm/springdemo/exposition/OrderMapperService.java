package com.ibm.springdemo.exposition;

import com.ibm.springdemo.domain.Order;
import com.ibm.springdemo.dto.OrderDto;
import com.ibm.springdemo.service.ConsultItemService;
import com.ibm.springdemo.service.ConsultOrderService;
import com.ibm.springdemo.service.ConsultUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
                .id(dto.id)
                .time(dto.time)
                .status(dto.status)
                .user(userService.consult(dto.userId))
                .itemsID(dto.itemsID.stream().map(item -> itemService.consult(item).getId()).collect(Collectors.toList()))
                .build();

    }

    public OrderDto mapFromDomain(Order order) {
        return OrderDto.builder()
                .id(order.getId())
                .time(order.getTime())
                .status(order.getStatus())
                .userId(order.getUser().getId())
                .itemsID(order.getItemsID())
                .build();
    }
}
