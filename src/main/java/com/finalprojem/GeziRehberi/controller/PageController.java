package com.finalprojem.GeziRehberi.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String home() { return "index"; }

    @GetMapping("/index")
    public String index() { return "index"; }

    @GetMapping("/login")
    public String login() { return "login"; }

    @GetMapping("/register")
    public String register() { return "register"; }

    @GetMapping("/admin-panel")
    public String adminPanel() { return "admin-panel"; }

    @GetMapping("/profile")
    public String profile() { return "profile"; }
    
    @GetMapping("/place-detail")
    public String placeDetail() { return "place-detail"; }
    
    @GetMapping("/place-add")
    public String placeAdd() { return "place-add"; }
    
    @GetMapping("/place-edit")
    public String placeEdit() { return "place-edit"; }
    
    @GetMapping("/city-add")
    public String cityAdd() { return "city-add"; }
}