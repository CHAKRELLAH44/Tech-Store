package com.project.springbootproject.controller;


import com.project.springbootproject.entity.User;
import com.project.springbootproject.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/articles";
    }

    // Affiche le formulaire d'inscription
    @GetMapping("/register")
    public String showRegisterForm() {
        return "register"; // Crée register.html dans templates
    }

    // Traite le formulaire d'inscription
    @PostMapping("/register")
    public String registerUser(@RequestParam String username,
                               @RequestParam String password) {
        String encodedPassword = passwordEncoder.encode(password);

        User user = new User();
        user.setUsername(username);
        user.setPassword(encodedPassword);

        userRepository.save(user);

        return "redirect:/login";
    }
}
