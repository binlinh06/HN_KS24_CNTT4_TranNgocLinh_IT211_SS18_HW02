package org.example.it211_ss18_hw02.service;

import org.example.it211_ss18_hw02.entity.Product;
import org.example.it211_ss18_hw02.exception.NotFoundException;
import org.example.it211_ss18_hw02.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository repo;

    @Override
    public List<Product> getAll() {
        return repo.findAll();
    }

    @Override
    public Product create(Product product) {
        return repo.save(product);
    }

    @Override
    public Product update(Long id, Product product) {
        Product p = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Not found"));

        p.setName(product.getName());
        p.setDescription(product.getDescription());
        p.setPrice(product.getPrice());
        p.setSize(product.getSize());
        p.setToppings(product.getToppings());

        return repo.save(p);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}