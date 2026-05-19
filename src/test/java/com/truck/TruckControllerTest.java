package com.truck;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TruckController.class)
class TruckControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void healthEndpointReturnsOK() throws Exception {
        mockMvc.perform(get("/api/trucks/health"))
               .andExpect(status().isOk())
               .andExpect(content().string("OK"));
    }

    @Test
    void getAllTrucksReturnsList() throws Exception {
        mockMvc.perform(get("/api/trucks"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.length()").value(3))
               .andExpect(jsonPath("$[0].model").value("Mercedes SK 1844"))
               .andExpect(jsonPath("$[0].engine").value("OM 442 LA"));
    }
}
