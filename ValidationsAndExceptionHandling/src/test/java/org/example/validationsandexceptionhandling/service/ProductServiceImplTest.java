package org.example.validationsandexceptionhandling.service;

import org.example.validationsandexceptionhandling.dto.ProductRequest;
import org.example.validationsandexceptionhandling.entity.Product;
import org.example.validationsandexceptionhandling.exception.ResourceNotFoundException;
import org.example.validationsandexceptionhandling.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    @Mock
    ProductRepository repository;

    @InjectMocks
    ProductServiceImpl service;

    @Test
    void shouldThrowExceptionWhenProductNotFound() {

        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getById(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Product with id 99 not found");
    }

    @Test
    void shouldThrowExceptionWhenUpdatingMissingProduct() {

        ProductRequest request =
                new ProductRequest("Laptop", 1000.0, 10);

        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.update(99L, request))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}