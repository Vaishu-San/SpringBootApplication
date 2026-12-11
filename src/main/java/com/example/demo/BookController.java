package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookController {

    @GetMapping("/")
    public String home() {
        return "Welcome to BookStash!";
    }

    @GetMapping("/books")
    public String getBooks() {
        return "Available Books: Java, Python, AWS";
    }

    @GetMapping("/students")
    public String getStudents() {
        return "Registered Students: 150";
    }
}
