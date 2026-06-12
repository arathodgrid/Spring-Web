package org.example.validationsandexceptionhandling.service;



import org.example.validationsandexceptionhandling.dto.ProductRequest;
import org.example.validationsandexceptionhandling.dto.ProductResponse;

import java.util.List;

public interface ProductService {

    ProductResponse create(ProductRequest request);

    ProductResponse getById(Long id);

    List<ProductResponse> getAll();

    ProductResponse update(Long id, ProductRequest request);

    void delete(Long id);

}
