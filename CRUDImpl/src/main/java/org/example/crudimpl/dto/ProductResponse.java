package org.example.crudimpl.dto;

public record ProductResponse (
        Long id,
        String name,
        Double price,
        Integer quantity
){
}
