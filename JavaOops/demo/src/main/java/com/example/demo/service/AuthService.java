package com.example.demo.service;
import com.example.demo.model.User;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class AuthService {
    private List<User> users = new ArrayList<>();

    public String register(User user) {
        for (User u : users) {
            if (u.getUsername().equals(user.getUsername())) {
                return "Username already exists!";
            }
        }
        users.add(user);
        return "User registered successfully!";
    }

    public boolean login(String username, String password) {
        return users.stream()
                .anyMatch(u -> u.getUsername().equals(username) && u.getPassword().equals(password));
    }
}
