package com.yuli.catalog.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.yuli.catalog.entity.Product;
import com.yuli.catalog.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> findByCategory(Long categoryId) {
        return productRepository.findByCategoryId(categoryId);
    }
}
