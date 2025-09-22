package com.nhathuy.crudjpa30.repository;

import com.nhathuy.crudjpa30.domain.Video;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface VideoRepository extends JpaRepository<Video, Long> {

    @Query("SELECT v FROM Video v WHERE (:q IS NULL OR v.title LIKE %:q% OR v.description LIKE %:q%)")
    Page<Video> search(@Param("q") String query, Pageable pageable);
}


