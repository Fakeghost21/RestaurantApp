package com.ibm.springdemo.exposition;

import com.ibm.springdemo.domain.Orders;
import com.ibm.springdemo.dto.OrderDto;
import com.ibm.springdemo.service.ConsultItemService;
import com.ibm.springdemo.service.ConsultOrderService;
import com.ibm.springdemo.service.ConsultUsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OrderMapperService {

    @Autowired
    private ConsultUsersService userService;
    
    @Autowired
    private ConsultOrderService publisherService;

    @Autowired
    private ConsultItemService itemService;

    public Orders mapToDomainForCreate(OrderDto dto) {

        Orders order = mapToDomain(dto);
        order.setId(UUID.randomUUID().toString());
        return order;

    }

    public Orders mapToDomainForUpdate(OrderDto dto, String orderId) {

        Orders order = mapToDomain(dto);
        order.setId(orderId);
        return order;

    }

    private Orders mapToDomain(OrderDto dto) {

        return Orders.builder()
                .id(dto.id)
                .time(dto.time)
                .status(dto.status)
                .users(userService.consult(dto.userId))
                .build();

    }

    public OrderDto mapFromDomain(Orders order) {
        return OrderDto.builder()
                .id(order.getId())
                .time(order.getTime())
                .status(order.getStatus())
                .userId(order.getUsers().getId())
                .build();
    }
}
