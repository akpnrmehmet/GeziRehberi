package com.finalprojem.GeziRehberi.service;

import com.finalprojem.GeziRehberi.dto.UserDto;
import com.finalprojem.GeziRehberi.entity.User;
import com.finalprojem.GeziRehberi.repository.UserRepository;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder; // Eklendi
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder; // Eklendi

    // Constructor'a PasswordEncoder'ı da ekliyoruz
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public String saveUser(UserDto userDto) {
        User user = new User();
        user.setUsername(userDto.getUsername());
        user.setEmail(userDto.getEmail()); // YENİ EKLENEN SATIR
        
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));

        userRepository.save(user);
        return "Kullanıcı başarıyla kaydedildi: " + user.getUsername();
    }
    
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}