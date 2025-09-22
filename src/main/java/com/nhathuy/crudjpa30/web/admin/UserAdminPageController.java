package com.nhathuy.crudjpa30.web.admin;

import com.nhathuy.crudjpa30.domain.AppUser;
import com.nhathuy.crudjpa30.service.AppUserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/users")
public class UserAdminPageController {

    private final AppUserService appUserService;

    public UserAdminPageController(AppUserService appUserService) {
        this.appUserService = appUserService;
    }

    @GetMapping
    public String list(@RequestParam(value = "q", required = false) String q,
                       @RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "10") int size,
                       Model model) {
        Page<AppUser> users = appUserService.search(q, PageRequest.of(page, size));
        model.addAttribute("users", users);
        model.addAttribute("q", q);
        return "admin/user/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("user", new AppUser());
        return "admin/user/form";
    }

    @PostMapping
    public String create(@ModelAttribute("user") AppUser user, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "admin/user/form";
        }
        appUserService.create(user);
        return "redirect:/admin/users";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        AppUser user = appUserService.getById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        model.addAttribute("user", user);
        return "admin/user/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @ModelAttribute("user") AppUser user, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "admin/user/form";
        }
        appUserService.update(id, user);
        return "redirect:/admin/users";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        appUserService.delete(id);
        return "redirect:/admin/users";
    }
}


