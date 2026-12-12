package com.codewith.firstApp.Controllers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(OrderController.class)
@AutoConfigureMockMvc(addFilters = false)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getOrderReturnsRequestedOrderDetails() throws Exception {
        mockMvc.perform(get("/api/order").param("id", "42"))
                .andExpect(status().isOk())
                .andExpect(content().string("Order ID: 42 - Details not implemented yet."));
    }

    @Test
    void getOrderUsesDefaultIdWhenRequestParamMissing() throws Exception {
        mockMvc.perform(get("/api/order"))
                .andExpect(status().isOk())
                .andExpect(content().string("Order ID: 0 - Details not implemented yet."));
    }
}