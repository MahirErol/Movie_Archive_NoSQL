package com.example.moviesystem.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@Slf4j
public class TestController {

    @GetMapping("/test-admin")
    public String testAdmin() {
        log.info("Test admin endpoint accessed");
        return "admin/dashboard";
    }

    @GetMapping("/test-simple")
    public String testSimple() {
        log.info("Test simple endpoint accessed");
        return "index";
    }
}
