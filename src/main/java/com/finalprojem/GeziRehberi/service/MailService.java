package com.finalprojem.GeziRehberi.service;

import com.finalprojem.GeziRehberi.dto.MailDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class MailService {

    private final WebClient webClient;

    public MailService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("http://16.171.165.65:8000").build();
    }

    public void mailGonder(String email, String baslik, String mesaj) {
        MailDTO dto = new MailDTO();
        dto.setEmail(email);
        dto.setBaslik(baslik);
        dto.setMesaj(mesaj);

        // Python servisine istek atılıyor
        webClient.post()
                .uri("/send-mail")
                .bodyValue(dto)
                .retrieve()
                .bodyToMono(String.class)
                .doOnSuccess(res -> System.out.println("MAIL BAŞARILI: " + res))
                .doOnError(err -> System.err.println("MAIL HATASI: " + err.getMessage()))
                .subscribe();
    }
}