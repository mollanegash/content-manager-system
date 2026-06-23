package com.mollanegash.insurance.content_manager.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DocumentController {
	@GetMapping("/")
    public String home() {
        return "Welcome to the Content Manager Application! The system is running.";
    }
}
