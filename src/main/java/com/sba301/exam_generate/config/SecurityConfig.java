package com.sba301.exam_generate.config;

import com.sba301.exam_generate.fillter.CustomAuthenFillter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {
    @Autowired
    private CustomAuthenFillter customAuthenFillter;
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of("*"));  // Allow all origins
        configuration.setAllowedMethods(List.of("*"));
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setExposedHeaders(List.of("*"));
        // Allow the frontend origin (no wildcard path)
        configuration.setAllowedOrigins(List.of("http://localhost:8088"));
        // Allow common HTTP methods including preflight OPTIONS
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        // Allow all headers from client
        configuration.setAllowedHeaders(List.of("*"));
        // Expose Authorization header (or other headers you need on client)
        configuration.setExposedHeaders(List.of("Authorization", "Content-Type"));
        configuration.setAllowCredentials(true);
        // Allow origin patterns as fallback
        configuration.setAllowedOriginPatterns(List.of("http://localhost:8088"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .cors(cors -> cors.configurationSource(request -> {
                    var cfg = new org.springframework.web.cors.CorsConfiguration();
                    cfg.setAllowedOrigins(java.util.List.of("http://localhost:8088"));
                    cfg.setAllowedMethods(java.util.List.of("GET","POST","PUT","DELETE","OPTIONS"));
                    cfg.setAllowedHeaders(java.util.List.of("Authorization","Content-Type","Accept"));
                    // Nếu bạn muốn client đọc header Authorization ở response:
                    cfg.setExposedHeaders(java.util.List.of("Authorization"));
                    cfg.setAllowCredentials(false);
                    return cfg;
                }))
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        // Open endpoints
                        .requestMatchers("/api/v1/auth/**",
                                "/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").permitAll()

                        .requestMatchers("/api/v1/admin/**").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.GET, "/api/v1/subjects/**", "/api/v1/grades/**",
                                "/api/v1/lessons/**", "/api/v1/objectives/**").hasAnyRole("ADMIN", "TEACHER")

                        .requestMatchers(HttpMethod.POST, "/api/v1/subjects/**", "/api/v1/grades/**",
                                "/api/v1/lessons/**", "/api/v1/objectives/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/v1/subjects/**", "/api/v1/grades/**",
                                "/api/v1/lessons/**", "/api/v1/objectives/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/subjects/**", "/api/v1/grades/**",
                                "/api/v1/lessons/**", "/api/v1/objectives/**").hasRole("ADMIN")

                        .requestMatchers("/api/v1/questions/**", "/api/v1/question-options/**").hasAnyRole("ADMIN", "TEACHER")

                        .requestMatchers("/api/v1/exam-matrices/**", "/api/v1/exams/**",
                                "/api/v1/matrix-lessons/**", "/api/v1/matrix-objectives/**",
                                "/api/v1/exam-specs/**").hasAnyRole("ADMIN", "TEACHER")

                        .anyRequest().authenticated()
                )
                .addFilterBefore(customAuthenFillter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration cfg) throws Exception {
        return cfg.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}