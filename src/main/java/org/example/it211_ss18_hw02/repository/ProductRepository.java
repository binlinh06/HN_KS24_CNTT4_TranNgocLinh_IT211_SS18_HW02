package org.example.it211_ss18_hw02.repository;

import org.example.it211_ss18_hw02.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
