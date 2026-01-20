package com.finalprojem.GeziRehberi.controller;

import com.finalprojem.GeziRehberi.entity.Blog;
import com.finalprojem.GeziRehberi.service.BlogService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/blogs")
public class BlogController {

    private final BlogService blogService;

    public BlogController(BlogService blogService) {
        this.blogService = blogService;
    }

    // --- LİSTELEME ---
    @GetMapping
    public List<Blog> getAllBlogs(@RequestParam(required = false) Long cityId) {
        return blogService.getAllBlogs(cityId);
    }
    
    // --- TEK BLOG GETİR ---
    @GetMapping("/{id}")
    public Blog getBlogById(@PathVariable Long id) {
        return blogService.getBlogById(id);
    }

    // --- 1. ADIM: BLOG EKLE (JSON) ---
    @PostMapping
    public Blog addBlog(@RequestBody BlogRequestDto blogDto) {
        Blog blog = new Blog();
        blog.setTitle(blogDto.getTitle());
        blog.setContent(blogDto.getContent());
        blog.setAuthor(blogDto.getAuthor());

        // Şehir Atama İşlemi
        blogService.assignCityToBlog(blog, blogDto.getCityId());

        return blogService.saveBlog(blog);
    }
    
    // --- 2. ADIM: RESİM YÜKLE ---
    @PostMapping("/{id}/image")
    public ResponseEntity<String> uploadImage(@PathVariable Long id, @RequestParam("file") MultipartFile file) throws IOException {
        String result = blogService.uploadImage(id, file);
        return ResponseEntity.ok(result);
    }
    
    // --- SİLME ---
    @DeleteMapping("/{id}")
    public void deleteBlog(@PathVariable Long id) {
        blogService.deleteBlog(id);
    }
    
    // --- GÜNCELLEME ---
    @PutMapping("/{id}")
    public Blog updateBlog(@PathVariable Long id, @RequestBody Blog blogDetails) {
        Blog existingBlog = blogService.getBlogById(id);
        
        existingBlog.setTitle(blogDetails.getTitle());
        existingBlog.setContent(blogDetails.getContent());
        existingBlog.setAuthor(blogDetails.getAuthor());
        
        // Eğer resim URL'i JSON içinde gelirse güncelle, gelmezse eskisini koru
        if(blogDetails.getImageUrl() != null) {
            existingBlog.setImageUrl(blogDetails.getImageUrl());
        }
        
        return blogService.saveBlog(existingBlog);
    }
    
    // --- DTO SINIFI ---
    // Lombok varsa burada da @Data kullanabilirsin, yoksa manuel getter/setter:
    public static class BlogRequestDto {
        private String title;
        private String content;
        private String author;
        private Long cityId; // EKLENDİ

        // Getter ve Setter'lar
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getContent() { return content; }
        public void setContent(String content) { this.content = content; }
        public String getAuthor() { return author; }
        public void setAuthor(String author) { this.author = author; }
        
        // Yeni Getter Setter
        public Long getCityId() { return cityId; }
        public void setCityId(Long cityId) { this.cityId = cityId; }
    }
}