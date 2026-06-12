package org.example.validationsandexceptionhandling.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.example.validationsandexceptionhandling.validation.ValidProductName;

public record ProductRequest(

        @NotBlank(message = "Product name is required")
        @ValidProductName
        String name,

        @NotNull(message = "Price is required")
        @Positive(message = "Price must be greater than 0")
        Double price,

        @NotNull(message = "Quantity is required")
        @Min(value = 0, message = "Quantity cannot be negative")
        Integer quantity

) {
}