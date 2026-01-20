package com.finalprojem.GeziRehberi.controller;

import com.finalprojem.GeziRehberi.dto.PlaceGeminiRequest;
import com.finalprojem.GeziRehberi.entity.Place;
import com.finalprojem.GeziRehberi.service.GeminiService;
import com.finalprojem.GeziRehberi.service.PlaceService; // KitapServisi yerine PlaceServisi

import java.util.Map;

import org.springframework.web.bind.annotation.*;

@RestController // [cite: 30]
@RequestMapping("/api/gemini") // [cite: 31]
public class GeminiController {

    private final GeminiService geminiService;
    private final PlaceService placeService;

    public GeminiController(GeminiService geminiService, PlaceService placeService) {
        this.geminiService = geminiService;
        this.placeService = placeService;
    }

    @PostMapping("/ask-place") // [cite: 39]
    public String askAboutPlace(@RequestBody PlaceGeminiRequest request) {
        // Mekanı veritabanından bul [cite: 44]
        Place place = placeService.getPlaceById(request.getPlaceId()); 
        
        // Yapay zekaya gidecek prompt'u hazırla [cite: 45-61]
        // Kitap alanlarını Mekan alanlarına çevirdik
        String prompt = """
            Aşağıda bilgileri verilen mekan hakkında kullanıcı sorusunu cevapla. 
            Cevabı turist rehberi edasıyla, samimi ve Türkçe ver.
            
            Mekan Bilgileri:
            Adı: %s
            Şehir: %s
            Açıklama: %s
            
            Kullanıcı Sorusu:
            %s
            """.formatted(
                place.getName(),
                place.getCity().getName(),
                place.getDescription(),
                request.getQuestion()
            );

        return geminiService.generateText(prompt); // [cite: 62]
    }
    
    
    
    
    
 // GeminiController.java içindeki ilgili kısımları şöyle düzeltin:

    @PostMapping("/planla") // Baştaki /api/gemini kısmını sildik
    public String planla(@RequestBody Map<String, String> data) {
        String sehir = data.get("sehir");
        String gun = data.get("gun");
        String ilgi = data.get("ilgi");

        String prompt = String.format(
            "%s şehrinde %s gün kalacağım. %s konularından hoşlanıyorum. " +
            "Bana saat saat detaylı, ulaşım ipuçları da içeren harika bir gezi rotası planlar mısın?", 
            sehir, gun, ilgi
        );

        return geminiService.generateText(prompt);
    }
    
    @PostMapping("/otomatik-yaz") // Baştaki /api/gemini kısmını sildik
    public String otomatikYaz(@RequestBody Map<String, String> data) { 
        // @RequestParam yerine @RequestBody (JSON) kullanmak JS tarafıyla daha uyumludur
        String mekanAdi = data.get("mekanAdi");
        String prompt = mekanAdi + " hakkında gezi rehberi formatında, turistlerin ilgisini çekecek, " +
                        "bilgilendirici ve profesyonel bir tanıtım yazısı yaz (maksimum 200 kelime).";
        return geminiService.generateText(prompt);
    }
}