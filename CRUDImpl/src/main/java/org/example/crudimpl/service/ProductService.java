package org.example.crudimpl.service;

import org.example.crudimpl.dto.ProductRequest;
import org.example.crudimpl.dto.ProductResponse;

import java.util.List;

public interface ProductService {

    ProductResponse create(ProductRequest request);

    ProductResponse getById(Long id);

    List<ProductResponse> getAll();

    ProductResponse update(Long id, ProductRequest request);

    void delete(Long id);

}
