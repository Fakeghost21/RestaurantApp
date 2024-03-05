//package com.ibm.springdemo.service;
//
//
//import com.ibm.springdemo.domain.Item;
//import com.ibm.springdemo.domain.Orders;
//import com.ibm.springdemo.domain.Users;
//import com.ibm.springdemo.infra.Constants;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
//import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.when;
//
//@SpringBootTest
//public class CreateOrderServiceTest {
//
//    @Autowired
//    private CreateOrderService sut;
//
//    @MockBean
//    private ConsultOrderService consultOrderService;
//
//    @MockBean
//    private ConsultUsersService consultUserService;
//
//    @MockBean
//    private ConsultItemService consultItemService;
//
//    private Orders order;
//
//    private MockMvc mockMvc;
//
//    @BeforeEach
//    void init(){
//
//        when(consultUserService.consult(any())).thenReturn(Users.builder()
//                .id("id_user")
//                .firstName("Mock")
//                .lastName("User")
//                .build());
//
//        when(consultItemService.consult(any())).thenReturn(Item.builder()
//                .name("Chicken")
//                .description("Roasted")
//                .id("id_chicken")
//                .build());
//
//        order = Orders.builder()
//                .id("id_order")
//                .time(LocalDateTime.parse("2024-03-03T12:00:00"))
//                .status(Constants.DELIVERED.getStatus())
//                .users(consultUserService.consult("id_user"))
//                .itemsID(List.of(consultItemService.consult("id_chicken")))
//                .build();
//    }
//
//    @Test
//    void shouldCreate() throws Exception {
//        mockMvc.perform(MockMvcRequestBuilders.post("localhost:8080/api/order",order))
//                .andExpect(MockMvcResultMatchers.status().isCreated());
//    }
//}
