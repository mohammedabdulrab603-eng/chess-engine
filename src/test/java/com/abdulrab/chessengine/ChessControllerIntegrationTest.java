package com.abdulrab.chessengine;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.annotation.GetMapping;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

@SpringBootTest
@AutoConfigureMockMvc
class ChessControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

     @Test
    void statusEndpointTest() throws Exception {

         mockMvc.perform(get("/api/chess/status"))
                .andExpect(status().isOk())
                .andExpect(content().string("Chess engine is running!"));
    }
}