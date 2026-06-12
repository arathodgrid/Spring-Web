package org.example.validationsandexceptionhandling.dto;

public record ProductResponse (
        Long id,
        String name,
        Double price,
        Integer quantity
){
}
