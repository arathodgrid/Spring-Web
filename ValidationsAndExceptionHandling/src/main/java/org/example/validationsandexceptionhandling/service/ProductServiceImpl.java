package org.example.validationsandexceptionhandling.service;

import org.example.validationsandexceptionhandling.dto.ProductRequest;
import org.example.validationsandexceptionhandling.dto.ProductResponse;
import org.example.validationsandexceptionhandling.entity.Product;
import org.example.validationsandexceptionhandling.exception.ResourceNotFoundException;
import org.example.validationsandexceptionhandling.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public ProductResponse create(ProductRequest request) {
        Product product = new Product();
        product.setName(request.name());
        product.setPrice(request.price());
        product.setQuantity(request.quantity());
        Product saved = productRepository.save(product);
        return map(saved);
    }

    @Override
    public ProductResponse getById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product with id " + id + " not found"));
        return map(product);
    }

    @Override
    public List<ProductResponse> getAll() {
        return productRepository.findAll().stream().map(this::map).toList();
    }

    @Override
    public ProductResponse update(Long id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product with id " + id + " not found"));

        product.setName(request.name());
        product.setQuantity(request.quantity());
        product.setPrice(request.price());
        return map(productRepository.save(product));
    }

    @Override
    public void delete(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product with id " + id + " not found"));

        productRepository.delete(product);
    }

    private ProductResponse map(Product product) {

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getQuantity()
        );
    }
}
