package com.yuli.catalog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.yuli.catalog.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
