package com.ibm.springdemo.service;

import com.ibm.springdemo.domain.Item;
import com.ibm.springdemo.domain.Orders;
import com.ibm.springdemo.domain.Users;
import com.ibm.springdemo.infra.Constants;
import com.ibm.springdemo.infra.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.when;

@SpringBootTest
public class DeleteOrderServiceTest {

    @Autowired
    private DeleteOrderService sut;

    @MockBean
    private ConsultOrderService consultOrderService;

    @MockBean
    private ConsultUsersService consultUserService;

    @MockBean
    private ConsultItemService consultItemService;

    @MockBean
    private OrderRepository repository;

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
                .build());

//        when(consultOrderService.consult(any())).thenReturn(Orders.builder()
//                .id("id_order")
//                .time(LocalDateTime.parse("2024-03-03T12:00:00"))
//                .status(Constants.DELIVERED.getStatus())
//                .users(consultUserService.consult("id_user"))
//                .itemsID(List.of(consultItemService.consult("id_chicken")))
//                .build());

        doReturn(Orders.builder()
                .id("id_order")
                .time(LocalDateTime.parse("2024-03-03T12:00:00"))
                .status(Constants.DELIVERED.getStatus())
                .users(consultUserService.consult("id_user"))
                .itemsID(List.of(consultItemService.consult("id_chicken")))
                .build()).when(consultOrderService).consult(any());

    }

    @Test
    void shouldDelete(){
        //assertThrows(Exception.class, () -> sut.deleteBookById("123"));
        assertDoesNotThrow(() -> sut.deleteBookById("id_order"));
    }
}
