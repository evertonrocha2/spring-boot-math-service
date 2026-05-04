package com.mathservice;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class MathControllerTest {

    @Autowired
    private MockMvc mockMvc;

    // --- ADD ---

    @Test
    void addGet() throws Exception {
        mockMvc.perform(get("/api/math/add?a=10&b=5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(15.0))
                .andExpect(jsonPath("$.operation").value("adição"));
    }

    @Test
    void addPost() throws Exception {
        mockMvc.perform(post("/api/math/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"a\": 10, \"b\": 5}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(15.0));
    }

    // --- SUBTRACT ---

    @Test
    void subtractGet() throws Exception {
        mockMvc.perform(get("/api/math/subtract?a=10&b=3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(7.0));
    }

    @Test
    void subtractPost() throws Exception {
        mockMvc.perform(post("/api/math/subtract")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"a\": 10, \"b\": 3}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(7.0));
    }

    // --- MULTIPLY ---

    @Test
    void multiplyGet() throws Exception {
        mockMvc.perform(get("/api/math/multiply?a=4&b=3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(12.0));
    }

    @Test
    void multiplyPost() throws Exception {
        mockMvc.perform(post("/api/math/multiply")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"a\": 4, \"b\": 3}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(12.0));
    }

    // --- DIVIDE ---

    @Test
    void divideGet() throws Exception {
        mockMvc.perform(get("/api/math/divide?a=10&b=2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(5.0));
    }

    @Test
    void dividePost() throws Exception {
        mockMvc.perform(post("/api/math/divide")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"a\": 10, \"b\": 2}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(5.0));
    }

    @Test
    void divideByZeroReturns400() throws Exception {
        mockMvc.perform(get("/api/math/divide?a=10&b=0"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Divisão por zero não é permitida"));
    }

    // --- POWER ---

    @Test
    void powerGet() throws Exception {
        mockMvc.perform(get("/api/math/power?a=2&b=10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(1024.0));
    }

    @Test
    void powerPost() throws Exception {
        mockMvc.perform(post("/api/math/power")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"a\": 2, \"b\": 10}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(1024.0));
    }
}
