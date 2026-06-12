package org.example.crudimpl;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.crudimpl.dto.ProductRequest;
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
class CrudImplApplicationTests {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @Test
    void shouldCreateProduct() throws Exception {

        ProductRequest request =
                new ProductRequest(
                        "Laptop",
                        75000.0,
                        10
                );

        mockMvc.perform(post("/products")
                        .contentType(
                                MediaType.APPLICATION_JSON)
                        .content(
                                objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name")
                        .value("Laptop"));
    }

    @Test
    void shouldGetAllProducts() throws Exception {

        mockMvc.perform(get("/products"))
                .andExpect(status().isOk());
    }

    @Test
    void shouldUpdateProduct() throws Exception {

        String product =
                """
                {
                  "name":"Mobile",
                  "price":25000,
                  "quantity":20
                }
                """;

        String response =
                mockMvc.perform(post("/products")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(product))
                        .andReturn()
                        .getResponse()
                        .getContentAsString();

        Long id =
                objectMapper.readTree(response)
                        .get("id")
                        .asLong();

        ProductRequest update =
                new ProductRequest(
                        "Updated Mobile",
                        30000.0,
                        15);

        mockMvc.perform(put("/products/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(update)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name")
                        .value("Updated Mobile"));
    }

    @Test
    void shouldDeleteProduct() throws Exception {

        String product =
                """
                {
                  "name":"Mouse",
                  "price":500,
                  "quantity":50
                }
                """;

        String response =
                mockMvc.perform(post("/products")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(product))
                        .andReturn()
                        .getResponse()
                        .getContentAsString();

        Long id =
                objectMapper.readTree(response)
                        .get("id")
                        .asLong();

        mockMvc.perform(delete("/products/" + id))
                .andExpect(status().isNoContent());
    }
}
