package com.nhathuy.crudjpa30.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RootController {

    @GetMapping("/")
    public String root() {
        // Return 204 so browser triggers HTTP Basic prompt via 401 from security when accessing protected routes
        return "forward:/api/admin/categories"; // protected; will cause security to challenge
    }
}


