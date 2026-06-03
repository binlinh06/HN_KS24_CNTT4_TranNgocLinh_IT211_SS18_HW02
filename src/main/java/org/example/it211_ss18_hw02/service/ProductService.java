package org.example.it211_ss18_hw02.service;

import org.example.it211_ss18_hw02.entity.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAll();
    Product create(Product product);
    Product update(Long id, Product product);
    void delete(Long id);
}