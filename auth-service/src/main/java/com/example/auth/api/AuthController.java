package com.example.auth.api;

import com.example.auth.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController @RequestMapping("/auth")
public class AuthController {

    private final JwtUtil jwtUtil;
    private final AuthenticationManager authManager;

    public AuthController(JwtUtil jwtUtil, AuthenticationManager authManager) {
        this.jwtUtil = jwtUtil; this.authManager = authManager;
    }

    @PostMapping("/login") public ResponseEntity<Map<String,String>> login(@RequestBody LoginRequest req) {
        try {
            Authentication a = authManager.authenticate(new UsernamePasswordAuthenticationToken(req.username(), req.password()));
            String token = jwtUtil.generateToken(req.username());
            return ResponseEntity.ok(Map.of("token", token));
        } catch (AuthenticationException ex) { return ResponseEntity.status(401).build(); }
    }
}
