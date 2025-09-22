package com.nhathuy.crudjpa30.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserHomeController {
    @GetMapping("/user/home")
    public String home() {
        return "user/home";
    }
}


