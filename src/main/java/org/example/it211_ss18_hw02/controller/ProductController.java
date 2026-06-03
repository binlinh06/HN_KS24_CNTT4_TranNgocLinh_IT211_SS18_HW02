package org.example.it211_ss18_hw02.controller;

import org.example.it211_ss18_hw02.entity.Product;
import org.example.it211_ss18_hw02.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService service;

    // Mọi user đều xem được
    @GetMapping
    public List<Product> getAll() {
        return service.getAll();
    }

    // ADMIN / STAFF mới được thêm
    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    @PostMapping
    public Product create(@RequestBody Product product) {
        return service.create(product);
    }

    // ADMIN / STAFF mới được sửa
    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    @PutMapping("/{id}")
    public Product update(@PathVariable Long id,
                          @RequestBody Product product) {
        return service.update(id, product);
    }

    // ADMIN / STAFF mới được xóa
    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
