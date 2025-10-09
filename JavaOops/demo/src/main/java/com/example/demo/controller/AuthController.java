package com.example.demo.controller;
import com.example.demo.dto.AuthRequest;
import com.example.demo.dto.AuthResponse;
import com.example.demo.model.User;
import com.example.demo.service.AuthService;
import jakarta.validation.Valid; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/auth")
public class AuthController {
      @Autowired
    private AuthService authService;
       @PostMapping("/register")
    public AuthResponse register( @Valid @RequestBody AuthRequest request) {
        String msg = authService.register(new User(request.getUsername(), request.getPassword()));
        return new AuthResponse(msg);
    }

        @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody AuthRequest request) {
        boolean success = authService.login(request.getUsername(), request.getPassword());
        if (success) {
            return new AuthResponse("Login successful!");
        } else {
            return new AuthResponse("Invalid credentials!");
        }
    }

    
}
