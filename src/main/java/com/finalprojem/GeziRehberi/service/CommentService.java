package com.finalprojem.GeziRehberi.service;

import com.finalprojem.GeziRehberi.dto.CommentDto;
import com.finalprojem.GeziRehberi.entity.Comment;
import com.finalprojem.GeziRehberi.entity.Place;
import com.finalprojem.GeziRehberi.entity.User;
import com.finalprojem.GeziRehberi.repository.CommentRepository;
import com.finalprojem.GeziRehberi.repository.PlaceRepository;
import com.finalprojem.GeziRehberi.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final PlaceRepository placeRepository;
    private final UserRepository userRepository;
    private final MailService mailService; // Mail servisi burada

    public CommentService(CommentRepository commentRepository, PlaceRepository placeRepository, UserRepository userRepository, MailService mailService) {
        this.commentRepository = commentRepository;
        this.placeRepository = placeRepository;
        this.userRepository = userRepository;
        this.mailService = mailService;
    }

    // Yorum Ekleme
    public Comment addComment(CommentDto dto, String username) {
        // 1. Mekanı Bul
        Place place = placeRepository.findById(dto.getPlaceId())
                .orElseThrow(() -> new RuntimeException("Mekan bulunamadı"));

        // 2. Kullanıcıyı Bul
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı"));

        // 3. Yorumu Oluştur
        Comment comment = new Comment();
        comment.setContent(dto.getContent());
        comment.setPlace(place);
        comment.setUser(user);

        // 4. Yorumu Kaydet
        Comment savedComment = commentRepository.save(comment);

        // --- MAİL GÖNDERME İŞLEMİ (Burayı tamamladık) ---
        // Eğer kullanıcının mail adresi varsa ona bildirim gönder
        if (user.getEmail() != null && !user.getEmail().isEmpty()) {
            try {
                String baslik = "Yorumunuz Yayınlandı! - Gezibilen";
                
                String mesaj = "Merhaba " + user.getUsername() + ",\n\n" +
                               place.getName() + " mekanına yaptığınız yorum başarıyla yayınlandı.\n\n" +
                               "Yorumunuz: \"" + dto.getContent() + "\"\n\n" +
                               "Katkılarınız için teşekkür ederiz.\n" +
                               "Gezibilen Ekibi";

                // Python servisine isteği atıyoruz
                mailService.mailGonder(user.getEmail(), baslik, mesaj);
                System.out.println("Mail isteği gönderildi: " + user.getEmail());
                
            } catch (Exception e) {
                // Mail gönderilemezse bile yorum iptal olmamalı, sadece logluyoruz.
                System.err.println("Mail gönderirken hata oluştu: " + e.getMessage());
            }
        }
        // ------------------------------------------------

        return savedComment;
    }

    // Bir mekanın yorumlarını getir
    public List<Comment> getCommentsByPlace(Long placeId) {
        return commentRepository.findByPlaceId(placeId);
    }
}