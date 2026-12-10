package com.luxeretail.orderservice;

import com.luxeretail.orderservice.controller.OrderController;
import com.luxeretail.orderservice.service.OrderService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Collections;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class OrderControllerTest {
    @Test
    void shouldReturnOrders() throws Exception {
        OrderService service = Mockito.mock(OrderService.class);
        Mockito.when(service.getAllOrders()).thenReturn(Collections.emptyList());
        MockMvc mvc = MockMvcBuilders.standaloneSetup(new OrderController(service)).build();
        mvc.perform(get("/api/orders")).andExpect(status().isOk());
    }
}