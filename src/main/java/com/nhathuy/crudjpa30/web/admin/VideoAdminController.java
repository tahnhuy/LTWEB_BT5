package com.nhathuy.crudjpa30.web.admin;

import com.nhathuy.crudjpa30.domain.Video;
import com.nhathuy.crudjpa30.service.VideoService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/videos")
public class VideoAdminController {

    private final VideoService videoService;

    public VideoAdminController(VideoService videoService) {
        this.videoService = videoService;
    }

    @PostMapping
    public ResponseEntity<Video> create(@RequestBody Video video) {
        return new ResponseEntity<>(videoService.create(video), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Video> get(@PathVariable Long id) {
        return videoService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Video> update(@PathVariable Long id, @RequestBody Video video) {
        return ResponseEntity.ok(videoService.update(id, video));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        videoService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public Page<Video> search(@RequestParam(value = "q", required = false) String q,
                              @RequestParam(defaultValue = "0") int page,
                              @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return videoService.search(q, pageable);
    }
}


