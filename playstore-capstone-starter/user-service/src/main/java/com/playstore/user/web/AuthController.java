package com.playstore.user.web;

import com.playstore.user.model.User;
import com.playstore.user.repo.UserRepo;
import com.playstore.user.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserRepo users;
    public AuthController(UserRepo users) { this.users = users; }

    record LoginReq(String email, String password) {}
    record RegisterReq(String name, String email, String password) {}

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterReq req) {
        User u = new User();
        u.setName(req.name());
        u.setEmail(req.email());
        u.setPasswordHash(BCrypt.hashpw(req.password(), BCrypt.gensalt()));
        users.save(u);
        return ResponseEntity.ok(Map.of("id", u.getId(), "email", u.getEmail()));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginReq req) {
        User u = users.findByEmail(req.email()).orElse(null);
        if (u == null || !BCrypt.checkpw(req.password(), u.getPasswordHash())) {
            return ResponseEntity.status(401).body(Map.of("error", "invalid credentials"));
        }
        Map<String,Object> claims = new HashMap<>();
        claims.put("role", "USER");
        claims.put("uid", u.getId());
        String token = JwtUtil.generate(claims, u.getEmail());
        return ResponseEntity.ok(Map.of("token", token));
    }
}
