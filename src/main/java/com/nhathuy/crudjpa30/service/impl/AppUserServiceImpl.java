package com.nhathuy.crudjpa30.service.impl;

import com.nhathuy.crudjpa30.domain.AppUser;
import com.nhathuy.crudjpa30.repository.AppUserRepository;
import com.nhathuy.crudjpa30.service.AppUserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AppUserServiceImpl implements AppUserService {

    private final AppUserRepository appUserRepository;

    public AppUserServiceImpl(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
    }

    @Override
    public AppUser create(AppUser user) {
        return appUserRepository.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public java.util.Optional<AppUser> getById(Long id) {
        return appUserRepository.findById(id);
    }

    @Override
    public AppUser update(Long id, AppUser updated) {
        AppUser existing = appUserRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        existing.setUsername(updated.getUsername());
        existing.setPassword(updated.getPassword());
        existing.setEmail(updated.getEmail());
        existing.setRole(updated.getRole());
        return appUserRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        appUserRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AppUser> search(String q, Pageable pageable) {
        return appUserRepository.search(q, pageable);
    }
}


