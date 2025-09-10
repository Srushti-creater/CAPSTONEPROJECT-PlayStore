package com.playstore.owner.web;

import com.playstore.owner.model.Owner;
import com.playstore.owner.repo.OwnerRepo;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.web.bind.annotation.*;

import java.security.Key;
import java.util.Date;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final OwnerRepo owners;
    private static final Key key = Keys.hmacShaKeyFor("change-me-please-change-me-please-123456".getBytes());
    public AuthController(OwnerRepo owners) { this.owners = owners; }

    record RegisterReq(String name, String email, String password) {}
    record LoginReq(String email, String password) {}

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterReq req) {
        Owner o = new Owner();
        o.setName(req.name());
        o.setEmail(req.email());
        o.setPasswordHash(BCrypt.hashpw(req.password(), BCrypt.gensalt()));
        owners.save(o);
        return ResponseEntity.ok(Map.of("id", o.getId(), "email", o.getEmail()));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginReq req) {
        Owner o = owners.findByEmail(req.email()).orElse(null);
        if (o == null || !BCrypt.checkpw(req.password(), o.getPasswordHash())) {
            return ResponseEntity.status(401).body(Map.of("error", "invalid credentials"));
        }
        String token = Jwts.builder()
                .claim("role","OWNER")
                .claim("oid", o.getId())
                .setSubject(o.getEmail())
                .setIssuer("playstore-owner")
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+1000*60*60*12))
                .signWith(key, SignatureAlgorithm.HS256).compact();
        return ResponseEntity.ok(Map.of("token", token));
    }
}
