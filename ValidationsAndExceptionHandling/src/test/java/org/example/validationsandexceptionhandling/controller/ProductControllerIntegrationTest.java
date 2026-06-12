package org.example.validationsandexceptionhandling.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.validationsandexceptionhandling.dto.ProductRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ProductControllerIntegrationTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @Test
    void shouldReturn400ForInvalidRequest() throws Exception {

        ProductRequest request =
                new ProductRequest("", -10.0, -1);

        mockMvc.perform(
                        post("/products")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request))
                )
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title")
                        .value("Validation Failed"))
                .andExpect(jsonPath("$.errors.name").exists())
                .andExpect(jsonPath("$.errors.price").exists())
                .andExpect(jsonPath("$.errors.quantity").exists());
    }

    @Test
    void shouldReturn400ForCustomValidator() throws Exception {

        ProductRequest request =
                new ProductRequest("123Laptop", 1000.0, 5);

        mockMvc.perform(
                        post("/products")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request))
                )
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.name").exists());
    }

    @Test
    void shouldReturn404WhenProductNotFound() throws Exception {

        mockMvc.perform(
                        get("/products/999999")
                )
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.title")
                        .value("Resource Not Found"))
                .andExpect(jsonPath("$.detail")
                        .exists());
    }
}