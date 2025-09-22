package com.nhathuy.crudjpa30.web.admin;

import com.nhathuy.crudjpa30.domain.AppUser;
import com.nhathuy.crudjpa30.domain.Category;
import com.nhathuy.crudjpa30.domain.Video;
import com.nhathuy.crudjpa30.repository.AppUserRepository;
import com.nhathuy.crudjpa30.repository.CategoryRepository;
import com.nhathuy.crudjpa30.service.VideoService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/videos")
public class VideoAdminPageController {

    private final VideoService videoService;
    private final CategoryRepository categoryRepository;
    private final AppUserRepository appUserRepository;

    public VideoAdminPageController(VideoService videoService, CategoryRepository categoryRepository, AppUserRepository appUserRepository) {
        this.videoService = videoService;
        this.categoryRepository = categoryRepository;
        this.appUserRepository = appUserRepository;
    }

    @GetMapping
    public String list(@RequestParam(value = "q", required = false) String q,
                       @RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "10") int size,
                       Model model) {
        Page<Video> videos = videoService.search(q, PageRequest.of(page, size));
        model.addAttribute("videos", videos);
        model.addAttribute("q", q);
        return "admin/video/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("video", new Video());
        populateDropdowns(model);
        return "admin/video/form";
    }

    @PostMapping
    public String create(@ModelAttribute Video video, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            populateDropdowns(model);
            return "admin/video/form";
        }
        videoService.create(video);
        return "redirect:/admin/videos";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Video video = videoService.getById(id).orElseThrow(() -> new IllegalArgumentException("Video not found"));
        model.addAttribute("video", video);
        populateDropdowns(model);
        return "admin/video/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Video video, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            populateDropdowns(model);
            return "admin/video/form";
        }
        videoService.update(id, video);
        return "redirect:/admin/videos";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        videoService.delete(id);
        return "redirect:/admin/videos";
    }

    private void populateDropdowns(Model model) {
        List<Category> categories = categoryRepository.findAll();
        List<AppUser> users = appUserRepository.findAll();
        model.addAttribute("categories", categories);
        model.addAttribute("users", users);
    }
}


