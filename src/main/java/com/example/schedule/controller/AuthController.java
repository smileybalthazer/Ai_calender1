package com.example.schedule.controller;

import com.example.schedule.entity.User;
import com.example.schedule.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    private final UserRepository repo;

    public AuthController(UserRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/register")
    public String register(@RequestBody User u) {
        repo.save(u);
        return "ok";
    }

    @PostMapping("/login")
    public String login(@RequestBody User u) {
        User user = repo.findByUsernameAndPassword(u.getUsername(), u.getPassword());

        if (user != null) {
            return "ok";
        }
        return "fail";
    }
}