package com.finalprojem.GeziRehberi;

import com.finalprojem.GeziRehberi.entity.Role;
import com.finalprojem.GeziRehberi.entity.User;
import com.finalprojem.GeziRehberi.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

@SpringBootApplication
public class GeziRehberiApplication {

    public static void main(String[] args) {
        SpringApplication.run(GeziRehberiApplication.class, args);
    }

    @Bean
    public CommandLineRunner run(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            
            // 1. Admin kullanıcısı var mı diye bakıyoruz
            Optional<User> existingAdmin = userRepository.findByUsername("admin");

            if (existingAdmin.isPresent()) {
                // VARSA: Sadece yetkisini ve şifresini güncelliyoruz (Silmek yok!)
                User admin = existingAdmin.get();
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole(Role.ROLE_ADMIN);
                userRepository.save(admin);
                System.out.println("LOG: Mevcut Admin kullanıcısı GÜNCELLENDİ.");
            } else {
                // YOKSA: Sıfırdan oluşturuyoruz
                User newAdmin = new User();
                newAdmin.setUsername("admin");
                newAdmin.setPassword(passwordEncoder.encode("admin123"));
                newAdmin.setRole(Role.ROLE_ADMIN);
                userRepository.save(newAdmin);
                System.out.println("LOG: Yeni Admin kullanıcısı OLUŞTURULDU.");
            }
        };
    }
}