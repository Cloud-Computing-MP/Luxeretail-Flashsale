package com.luxeretail.productservice;

import com.luxeretail.productservice.controller.ProductController;
import com.luxeretail.productservice.service.ProductService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Collections;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ProductControllerTest {
    @Test
    void shouldReturnProducts() throws Exception {
        ProductService service = Mockito.mock(ProductService.class);
        Mockito.when(service.getAllProducts()).thenReturn(Collections.emptyList());
        MockMvc mvc = MockMvcBuilders.standaloneSetup(new ProductController(service)).build();
        mvc.perform(get("/api/products")).andExpect(status().isOk());
    }
}