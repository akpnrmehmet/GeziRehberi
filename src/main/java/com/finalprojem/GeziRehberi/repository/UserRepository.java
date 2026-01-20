package com.finalprojem.GeziRehberi.repository;

import com.finalprojem.GeziRehberi.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Kullanıcı giriş yaparken (Login) isme göre arama yapacağız.
    // JPA bu metod isminden otomatik sorgu üretecek: "SELECT * FROM users WHERE username = ?"
    Optional<User> findByUsername(String username);
}