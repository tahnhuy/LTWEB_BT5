package com.nhathuy.crudjpa30.service;

import com.nhathuy.crudjpa30.domain.Video;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface VideoService {
    Video create(Video video);
    Optional<Video> getById(Long id);
    Video update(Long id, Video video);
    void delete(Long id);
    Page<Video> search(String q, Pageable pageable);
}


