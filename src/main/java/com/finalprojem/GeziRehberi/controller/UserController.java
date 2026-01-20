package com.finalprojem.GeziRehberi.controller;

import com.finalprojem.GeziRehberi.dto.LoginRequest;
import com.finalprojem.GeziRehberi.dto.UserDto;
import com.finalprojem.GeziRehberi.entity.User;
import com.finalprojem.GeziRehberi.service.UserService;
import com.finalprojem.GeziRehberi.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public UserController(UserService userService, JwtService jwtService, AuthenticationManager authenticationManager) {
        this.userService = userService;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/register")
    public String register(@RequestBody UserDto userDto) {
        return userService.saveUser(userDto);
    }

    // --- GÜNCELLENEN LOGIN METODU ---
    // Artık String değil, AuthResponse (JSON) döndürüyor
    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest loginRequest) {
        // 1. Kullanıcı adı ve şifre kontrolü
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
        );

        // 2. Başarılıysa Token ve Rol üret
        if (authentication.isAuthenticated()) {
            String token = jwtService.generateToken(loginRequest.getUsername());
            
            // Kullanıcıyı bul ve rolünü al
            User user = userService.findByUsername(loginRequest.getUsername()).orElseThrow();
            String role = user.getRole().name(); // Örn: ROLE_ADMIN veya ROLE_USER

            // İkisini paketleyip gönder
            return new AuthResponse(token, role);
        } else {
            throw new RuntimeException("Kullanıcı bilgileri geçersiz!");
        }
    }

    @GetMapping("/welcome")
    public String welcome() {
        return "Hoşgeldiniz! Token çalışıyor.";
    }
    
    @GetMapping("/me")
    public User getMyProfile(java.security.Principal principal) {
        return userService.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı"));
    }

    // --- CEVAP MODELİ (Bunu sınıfın içine en alta ekle) ---
    static class AuthResponse {
        private String token;
        private String role;

        public AuthResponse(String token, String role) {
            this.token = token;
            this.role = role;
        }

        public String getToken() { return token; }
        public String getRole() { return role; }
    }
}