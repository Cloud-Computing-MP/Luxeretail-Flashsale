package com.luxeretail.inventoryservice;

import com.luxeretail.inventoryservice.controller.InventoryController;
import com.luxeretail.inventoryservice.service.InventoryService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Collections;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class InventoryControllerTest {
    @Test
    void shouldReturnInventory() throws Exception {
        InventoryService service = Mockito.mock(InventoryService.class);
        Mockito.when(service.getAllInventory()).thenReturn(Collections.emptyList());
        MockMvc mvc = MockMvcBuilders.standaloneSetup(new InventoryController(service)).build();
        mvc.perform(get("/api/inventory")).andExpect(status().isOk());
    }
}