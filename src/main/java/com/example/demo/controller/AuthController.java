
package com.example.demo.controller;

import com.example.demo.dto.AuthRequest;
import com.example.demo.dto.AuthResponse;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {
    @Autowired private AuthenticationManager authManager;
    @Autowired private UserRepository repo;
    @Autowired private JwtUtil jwtUtil;

    @PostMapping("/auth")
    public AuthResponse auth(@RequestBody AuthRequest req){
        if (req.getEmail() == null || req.getSenha() == null) {
            return new AuthResponse(null, "Dados de autenticação inválidos");
        }
        System.out.println(req);
        authManager.authenticate(new UsernamePasswordAuthenticationToken(req.getEmail(), req.getSenha()));
        User u = repo.findByEmail(req.getEmail()).orElseThrow();
        String token = jwtUtil.generateToken(u.getEmail(), u.getRole());
        return new AuthResponse(token, "Bearer");
    }
}
