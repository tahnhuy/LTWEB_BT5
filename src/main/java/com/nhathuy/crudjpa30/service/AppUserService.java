package com.nhathuy.crudjpa30.service;

import com.nhathuy.crudjpa30.domain.AppUser;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface AppUserService {
    AppUser create(AppUser user);
    Optional<AppUser> getById(Long id);
    AppUser update(Long id, AppUser user);
    void delete(Long id);
    Page<AppUser> search(String q, Pageable pageable);
}


