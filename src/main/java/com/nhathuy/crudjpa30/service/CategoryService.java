package com.nhathuy.crudjpa30.service;

import com.nhathuy.crudjpa30.domain.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface CategoryService {
    Category create(Category category);
    Optional<Category> getById(Long id);
    Category update(Long id, Category category);
    void delete(Long id);
    Page<Category> search(String q, Pageable pageable);
}


