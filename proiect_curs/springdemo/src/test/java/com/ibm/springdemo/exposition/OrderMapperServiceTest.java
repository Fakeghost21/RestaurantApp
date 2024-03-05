package com.ibm.springdemo.exposition;

import com.ibm.springdemo.domain.Item;
import com.ibm.springdemo.domain.Orders;
import com.ibm.springdemo.domain.Users;
import com.ibm.springdemo.dto.OrderDto;
import com.ibm.springdemo.exposition.OrderMapperService;
import com.ibm.springdemo.infra.Constants;
import com.ibm.springdemo.service.ConsultItemService;
import com.ibm.springdemo.service.ConsultOrderService;
import com.ibm.springdemo.service.ConsultUsersService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.when;

@SpringBootTest
public class OrderMapperServiceTest {
    @Autowired
    OrderMapperService sut;

    @MockBean
    ConsultUsersService consultUserService;

    @MockBean
    ConsultItemService consultItemService;

    @MockBean
    ConsultOrderService consultOrderService;

    private OrderDto dto;
    private Orders order;

    @BeforeEach
    void init(){
        when(consultUserService.consult(any())).thenReturn(Users.builder()
                .id("id_user")
                .firstName("Mock")
                .lastName("User")
                .build());

        when(consultItemService.consult(any())).thenReturn(Item.builder()
                .name("Chicken")
                .description("Roasted")
                .id("id_chicken")
                .price(12.99)
                .build());

//        when(consultOrderService).consult(any()).thenReturn(Orders.builder()
//                .id("order_id")
//                .status("Pending")
//                .itemsID(List.of(consultItemService.consult("id_chicken")))
//                .users(consultUserService.consult("id_user"))
//                .build());
        doReturn(Orders.builder()
                .id("order_id")
                .status("Pending")
                .itemsID(List.of(consultItemService.consult("id_chicken")))
                .users(consultUserService.consult("id_user"))
                .build()).when(consultOrderService).consult(any());

        dto = OrderDto.builder()
                .id("id")
                .time(LocalDateTime.now())
                .status(Constants.DELIVERED.getStatus())
                .userId("id_user")
                .itemsID(List.of("id_chicken"))
                .build();
    }

    @Test
    void shouldMapToDomain(){
        Orders order = sut.mapToDomainForCreate(dto);

        assertNotEquals("id",order.getId());
        //assertTrue(order.getItemsID().stream().anyMatch(e -> e.getId().equals("id_chicken")));
        assertEquals("id_user",order.getUsers().getId());

    }

    @Test
    void shouldMapFromDomain(){
        OrderDto orderDto = sut.mapFromDomain(consultOrderService.consult("order_id"));

        assertEquals("order_id",orderDto.id);
        assertTrue(orderDto.itemsID.stream().anyMatch(e -> e.equals("id_chicken")));
        assertEquals("id_user",orderDto.userId);
    }
}
