package com.FoodDeliveryApp.controller;

import com.FoodDeliveryApp.model.User;
import com.FoodDeliveryApp.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) { this.userService = userService; }
    
    @GetMapping("/")
    public String home()
    {
    	return "project is running";
    }

    // Register endpoint
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        try {
            User saved = userService.register(user);
            return ResponseEntity.ok("Registered successfully!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Username already exists");
        }
    }

    // Login endpoint
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User loginRequest) {
        Optional<User> userOpt = userService.login(loginRequest.getUsername(), loginRequest.getPassword());
        if (userOpt.isPresent()) {
            return ResponseEntity.ok(userOpt.get().getRole());
        } else {
            return ResponseEntity.status(400).body("Invalid login");
        }
    }
}
