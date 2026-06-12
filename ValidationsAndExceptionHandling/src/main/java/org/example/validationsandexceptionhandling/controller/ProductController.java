package org.example.validationsandexceptionhandling.controller;


import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.example.validationsandexceptionhandling.dto.ProductRequest;
import org.example.validationsandexceptionhandling.dto.ProductResponse;
import org.example.validationsandexceptionhandling.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Validated
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse create(@Valid @RequestBody ProductRequest request){
        return productService.create(request);
    }

    @GetMapping
    public List<ProductResponse> getAll(){
        return productService.getAll();
    }

    @GetMapping("/{id}")
    public ProductResponse getById(
            @PathVariable @Positive(message = "Id must be positive") Long id) {
        return productService.getById(id);
    }

    @PutMapping("/{id}")
    public ProductResponse update(
            @PathVariable @Positive(message = "Id must be positive") Long id,
            @Valid @RequestBody ProductRequest request) {
        return productService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable @Positive(message = "Id must be positive") Long id) {
        productService.delete(id);
    }

}
