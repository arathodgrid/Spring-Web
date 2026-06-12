package org.example.crudimpl.dto;

public record ProductRequest(
        String name,
        Double price,
        Integer quantity
) {
}
