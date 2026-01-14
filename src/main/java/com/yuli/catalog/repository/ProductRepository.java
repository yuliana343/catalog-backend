package com.yuli.catalog.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.yuli.catalog.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategoryId(Long categoryId);
}
