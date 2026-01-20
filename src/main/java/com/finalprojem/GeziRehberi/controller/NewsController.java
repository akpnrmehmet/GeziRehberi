package com.finalprojem.GeziRehberi.controller;

import com.finalprojem.GeziRehberi.entity.News;
import com.finalprojem.GeziRehberi.service.NewsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/news")
public class NewsController {

    private final NewsService newsService;

    public NewsController(NewsService newsService) {
        this.newsService = newsService;
    }

    // --- LİSTELEME ---
    @GetMapping
    public List<News> getAllNews() { return newsService.getAllNews(); }

    @GetMapping("/{id}")
    public News getNewsById(@PathVariable Long id) { return newsService.getNewsById(id); }

    // --- 1. ADIM: HABER EKLE (JSON) ---
    @PostMapping
    public News createNews(@RequestBody NewsRequestDto newsDto) {
        News news = new News();
        news.setTitle(newsDto.getTitle());
        news.setContent(newsDto.getContent());
        news.setSource(newsDto.getSource());
        news.setDate(LocalDate.now()); // Tarihi otomatik atıyoruz
        
        return newsService.saveNews(news);
    }
    
    // --- 2. ADIM: RESİM YÜKLE ---
    @PostMapping("/{id}/image")
    public ResponseEntity<String> uploadImage(@PathVariable Long id, @RequestParam("file") MultipartFile file) throws IOException {
        String result = newsService.uploadImage(id, file);
        return ResponseEntity.ok(result);
    }

    // --- SİLME ---
    @DeleteMapping("/{id}")
    public void deleteNews(@PathVariable Long id) { newsService.deleteNews(id); }
    
    // --- GÜNCELLEME ---
    @PutMapping("/{id}")
    public News updateNews(@PathVariable Long id, @RequestBody News newsDetails) {
        News news = newsService.getNewsById(id);
        
        news.setTitle(newsDetails.getTitle());
        news.setContent(newsDetails.getContent());
        news.setSource(newsDetails.getSource());
        
        if(newsDetails.getImageUrl() != null) {
            news.setImageUrl(newsDetails.getImageUrl());
        }
        
        return newsService.saveNews(news);
    }

    // DTO Sınıfı
    public static class NewsRequestDto {
        private String title;
        private String content;
        private String source;

        // Getter-Setter
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getContent() { return content; }
        public void setContent(String content) { this.content = content; }
        public String getSource() { return source; }
        public void setSource(String source) { this.source = source; }
    }
}