package com.finalprojem.GeziRehberi.service;

import com.finalprojem.GeziRehberi.entity.Blog;
import com.finalprojem.GeziRehberi.entity.City;
import com.finalprojem.GeziRehberi.repository.BlogRepository;
import com.finalprojem.GeziRehberi.repository.CityRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.*;
import java.util.List;

@Service
public class BlogService {

	private final BlogRepository blogRepository;
    private final CityRepository cityRepository; // Eklendi

    // Constructor güncellendi
    public BlogService(BlogRepository blogRepository, CityRepository cityRepository) {
        this.blogRepository = blogRepository;
        this.cityRepository = cityRepository;
    }

    public List<Blog> getAllBlogs(Long cityId) {
        if (cityId != null) {
            return blogRepository.findByCityId(cityId);
        }
        return blogRepository.findAll();
    }
 // YENİ METOT: Blog'a şehir atama
    public void assignCityToBlog(Blog blog, Long cityId) {
        if (cityId != null) {
            City city = cityRepository.findById(cityId)
                    .orElseThrow(() -> new RuntimeException("Şehir bulunamadı"));
            blog.setCity(city);
        }
    }
    public Blog saveBlog(Blog blog) { return blogRepository.save(blog); }
    public void deleteBlog(Long id) { blogRepository.deleteById(id); }
    public Blog getBlogById(Long id) {
        return blogRepository.findById(id).orElseThrow(() -> new RuntimeException("Blog bulunamadı"));
    }

    // --- YENİ: RESİM YÜKLEME METODU (Uploads Klasörüne) ---
    public String uploadImage(Long id, MultipartFile file) throws IOException {
        Blog blog = getBlogById(id);
        
        String fileName = StringUtils.cleanPath(file.getOriginalFilename());
        Path uploadPath = Paths.get("uploads"); // Proje ana dizini

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        try (InputStream inputStream = file.getInputStream()) {
            Path filePath = uploadPath.resolve(fileName);
            Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
            
            blog.setImageUrl(fileName);
            blogRepository.save(blog);
            
            return "Resim yüklendi: " + fileName;
        } catch (IOException ioe) {
            throw new IOException("Dosya kaydedilemedi: " + fileName, ioe);
        }
    }
}