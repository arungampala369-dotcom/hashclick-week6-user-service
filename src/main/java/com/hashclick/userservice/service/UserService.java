package com.hashclick.userservice.service;
import com.hashclick.userservice.dto.*;
import com.hashclick.userservice.model.User;
import com.hashclick.userservice.repository.UserRepository;
import com.hashclick.userservice.security.JwtUtil;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {
    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwt;
    private final AuthenticationManager authManager;

    public UserService(UserRepository repo, PasswordEncoder encoder, JwtUtil jwt, AuthenticationManager authManager) {
        this.repo=repo; this.encoder=encoder; this.jwt=jwt; this.authManager=authManager;
    }

    public AuthResponse register(RegisterRequest r) {
        if (repo.existsByEmail(r.getEmail())) throw new IllegalArgumentException("Email already exists");
        User u = new User();
        u.setName(r.getName()); u.setEmail(r.getEmail()); u.setPassword(encoder.encode(r.getPassword()));
        repo.save(u);
        return new AuthResponse(jwt.generateToken(u.getEmail()), u.getName(), u.getEmail(), u.getRole().name());
    }

    public AuthResponse login(AuthRequest r) {
        authManager.authenticate(new UsernamePasswordAuthenticationToken(r.getEmail(), r.getPassword()));
        User u = repo.findByEmail(r.getEmail()).orElseThrow();
        return new AuthResponse(jwt.generateToken(u.getEmail()), u.getName(), u.getEmail(), u.getRole().name());
    }

    public User validateToken(String token) {
        if (!jwt.validateToken(token)) throw new RuntimeException("Invalid token");
        String email = jwt.extractEmail(token);
        return repo.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
    }

    public List<User> getAllUsers() { return repo.findAll(); }

    public User getUserById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("User not found: " + id));
    }
}
