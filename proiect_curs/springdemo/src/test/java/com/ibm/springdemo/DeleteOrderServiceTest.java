package com.ibm.springdemo;

import com.ibm.springdemo.domain.Item;
import com.ibm.springdemo.domain.Order;
import com.ibm.springdemo.domain.User;
import com.ibm.springdemo.dto.OrderDto;
import com.ibm.springdemo.infra.Constants;
import com.ibm.springdemo.service.ConsultItemService;
import com.ibm.springdemo.service.ConsultOrderService;
import com.ibm.springdemo.service.ConsultUserService;
import com.ibm.springdemo.service.DeleteOrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@SpringBootTest
public class DeleteOrderServiceTest {

    @Autowired
    private DeleteOrderService sut;

    @MockBean
    private ConsultOrderService consultOrderService;

    @MockBean
    private ConsultUserService consultUserService;

    @MockBean
    private ConsultItemService consultItemService;

    @BeforeEach
    void init(){

        when(consultUserService.consult(any())).thenReturn(User.builder()
                .id("id_user")
                .firstName("Mock")
                .lastName("User")
                .build());

        when(consultItemService.consult(any())).thenReturn(Item.builder()
                .name("Chicken")
                .description("Roasted")
                .id("id_chicken")
                .build());

        when(consultOrderService.consult(any())).thenReturn(Order.builder()
                .id("id_order")
                .time(LocalDateTime.parse("2024-03-03T12:00:00"))
                .status(Constants.DELIVERED)
                .user(consultUserService.consult("id_user"))
                .item(List.of(consultItemService.consult("id_chicken")))
                .build());
    }

    @Test
    void shouldDelete(){
        //assertThrows(Exception.class, () -> sut.deleteBookById("123"));
        assertDoesNotThrow(() -> sut.deleteBookById("id_order"));
    }
}
