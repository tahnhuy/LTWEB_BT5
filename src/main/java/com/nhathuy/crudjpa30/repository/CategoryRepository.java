package com.nhathuy.crudjpa30.repository;

import com.nhathuy.crudjpa30.domain.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    @Query("SELECT c FROM Category c WHERE (:q IS NULL OR c.name LIKE %:q% OR c.description LIKE %:q%)")
    Page<Category> search(@Param("q") String query, Pageable pageable);
}


