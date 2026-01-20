package com.finalprojem.GeziRehberi.controller;

import com.finalprojem.GeziRehberi.dto.CommentDto;
import com.finalprojem.GeziRehberi.entity.Comment;
import com.finalprojem.GeziRehberi.service.CommentService;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    // Yorum Ekle (Sadece Giriş Yapmış Kullanıcılar)
    @PostMapping("/add")
    public Comment addComment(@RequestBody CommentDto commentDto, Principal principal) {
        // Principal = O anki giriş yapmış kullanıcının bilgisi
        return commentService.addComment(commentDto, principal.getName());
    }

    // Yorumları Listele (Herkese Açık Olacak)
    @GetMapping("/{placeId}")
    public List<Comment> getComments(@PathVariable Long placeId) {
        return commentService.getCommentsByPlace(placeId);
    }
}