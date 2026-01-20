package com.finalprojem.GeziRehberi.service;

import com.finalprojem.GeziRehberi.entity.News;
import com.finalprojem.GeziRehberi.repository.NewsRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.*;
import java.util.List;

@Service
public class NewsService {
    private final NewsRepository newsRepository;

    public NewsService(NewsRepository newsRepository) {
        this.newsRepository = newsRepository;
    }

    public List<News> getAllNews() { return newsRepository.findAll(); }
    public News saveNews(News news) { return newsRepository.save(news); }
    public void deleteNews(Long id) { newsRepository.deleteById(id); }
    public News getNewsById(Long id) {
        return newsRepository.findById(id).orElseThrow(() -> new RuntimeException("Haber bulunamadı"));
    }

    // --- YENİ: RESİM YÜKLEME METODU ---
    public String uploadImage(Long id, MultipartFile file) throws IOException {
        News news = getNewsById(id);
        String fileName = StringUtils.cleanPath(file.getOriginalFilename());
        Path uploadPath = Paths.get("uploads");

        if (!Files.exists(uploadPath)) Files.createDirectories(uploadPath);

        try (InputStream inputStream = file.getInputStream()) {
            Path filePath = uploadPath.resolve(fileName);
            Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
            
            news.setImageUrl(fileName);
            newsRepository.save(news);
            return fileName;
        } catch (IOException ioe) {
            throw new IOException("Dosya kaydedilemedi: " + fileName, ioe);
        }
    }
}