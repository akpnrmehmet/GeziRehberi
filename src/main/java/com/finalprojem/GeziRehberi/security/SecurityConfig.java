package com.finalprojem.GeziRehberi.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;

    public SecurityConfig(JwtAuthFilter jwtAuthFilter) {
        this.jwtAuthFilter = jwtAuthFilter;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(AbstractHttpConfigurer::disable)
            .cors(org.springframework.security.config.Customizer.withDefaults()) 
            .authorizeHttpRequests(auth -> auth
                // --- 1. HALKA AÇIK İŞLEMLER ---
                .requestMatchers(HttpMethod.POST, "/api/places/add").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/places/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/cities/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/hotels/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/blogs/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/news/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/tours/**").permitAll()
                
                // --- YENİ EKLENEN: YAPAY ZEKA HERKESE AÇIK ---
                .requestMatchers("/api/gemini/**").permitAll() 
                // ---------------------------------------------

                .requestMatchers("/news.html", "/tours.html").permitAll()
                
                .requestMatchers("/css/*", "/js/", "/images/*", "/style.css", "/favicon.ico").permitAll()
                
                .requestMatchers("/", "/index.html", "/hotels.html", "/blog.html", "/login.html", "/register.html", 
                                 "/place-detail.html", "/blog-detail.html","/hotels-detail.html","/tour-detail.html","/news-detail.html", "/about.html", "/contact.html", "/fragments.html").permitAll()

                .requestMatchers("/api/users/*", "/api/auth/*").permitAll() 

                // --- 2. ADMİN SAYFALARI ---
                .requestMatchers("/admin-panel.html", 
                                 "/place-add.html", "/place-edit.html", 
                                 "/city-add.html",
                                 "/tour-add.html","/tour-edit.html", 
                                 "/news-add.html","/news-edit.html", 
                                 "/hotel-add.html", "/hotel-edit.html", 
                                 "/blog-add.html",  "/blog-edit.html",    
                                 "/profile.html").permitAll()

                .anyRequest().authenticated()
            )
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .formLogin(AbstractHttpConfigurer::disable)
            .httpBasic(AbstractHttpConfigurer::disable)
            
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }
}