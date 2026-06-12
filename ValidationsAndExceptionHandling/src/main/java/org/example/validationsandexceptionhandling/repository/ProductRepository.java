package org.example.validationsandexceptionhandling.repository;


import org.example.validationsandexceptionhandling.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
