package com.nhathuy.crudjpa30.repository;

import com.nhathuy.crudjpa30.domain.AppUser;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByUsername(String username);

    @Query("SELECT u FROM AppUser u WHERE (:q IS NULL OR u.username LIKE %:q% OR u.email LIKE %:q% OR u.role LIKE %:q%)")
    Page<AppUser> search(@Param("q") String q, Pageable pageable);
}


