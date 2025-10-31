package com.blogpessoal.login_service.controller;

import com.blogpessoal.login_service.entity.User;
import com.blogpessoal.login_service.security.JwtUtil;
import com.blogpessoal.login_service.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        User saved = userService.register(user);

        Map<String, Object> response = new HashMap<>();
        response.put("id", saved.getId());
        response.put("username", saved.getUsername());
        response.put("email", saved.getEmail());
        response.put("role", saved.getRole());
        response.put("message", "Usuário registrado com sucesso");

        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        Optional<User> found = userService.findByUsername(user.getUsername());

        if (found.isEmpty() || !userService.checkPassword(found.get(), user.getPassword())) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Usuário ou senha inválidos");
            return ResponseEntity.status(401).body(error);
        }

        String token = jwtUtil.generateToken(found.get().getUsername());
        Map<String, String> response = new HashMap<>();
        response.put("token", token);
        response.put("username", found.get().getUsername());

        return ResponseEntity.ok(response);
    }
}
