package com.nhathuy.crudjpa30.service.impl;

import com.nhathuy.crudjpa30.domain.Video;
import com.nhathuy.crudjpa30.repository.VideoRepository;
import com.nhathuy.crudjpa30.service.VideoService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class VideoServiceImpl implements VideoService {

    private final VideoRepository videoRepository;

    public VideoServiceImpl(VideoRepository videoRepository) {
        this.videoRepository = videoRepository;
    }

    @Override
    public Video create(Video video) {
        return videoRepository.save(video);
    }

    @Override
    @Transactional(readOnly = true)
    public java.util.Optional<Video> getById(Long id) {
        return videoRepository.findById(id);
    }

    @Override
    public Video update(Long id, Video updated) {
        Video existing = videoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Video not found"));
        existing.setTitle(updated.getTitle());
        existing.setDescription(updated.getDescription());
        existing.setUrl(updated.getUrl());
        existing.setCategory(updated.getCategory());
        existing.setUser(updated.getUser());
        return videoRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        videoRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Video> search(String q, Pageable pageable) {
        return videoRepository.search(q, pageable);
    }
}


