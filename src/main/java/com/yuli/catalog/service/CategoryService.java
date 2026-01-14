package com.yuli.catalog.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.yuli.catalog.entity.Category;
import com.yuli.catalog.repository.CategoryRepository;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> findAll() {
        return categoryRepository.findAll();
    }
}
