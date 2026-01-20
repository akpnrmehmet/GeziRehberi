package com.finalprojem.GeziRehberi.security;

import com.finalprojem.GeziRehberi.entity.User;
import com.finalprojem.GeziRehberi.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService; // Spring'in hazır interface'i
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. Veritabanına git, bu isme sahip kullanıcıyı bul
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Kullanıcı bulunamadı: " + username));
        
        // 2. Log basalım ki yetkinin yüklendiğini gör
        System.out.println("DEBUG: Veritabanından çekilen kullanıcı: " + user.getUsername());
        System.out.println("DEBUG: Kullanıcının Rolü: " + user.getRole());
        System.out.println("DEBUG: Spring'e bildirilen Yetkiler: " + user.getAuthorities());

        // 3. User nesnesini (UserDetails'i implemente ettiği için) direkt döndür
        return user;
    }
}