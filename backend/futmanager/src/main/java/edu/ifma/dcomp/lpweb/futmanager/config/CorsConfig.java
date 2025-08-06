package edu.ifma.dcomp.lpweb.futmanager.config;
// src/main/java/com/seu-pacote/config/CorsConfig.java

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("http://localhost:3000") // Permite acesso do seu frontend
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // Permite os métodos que você precisa
                .allowedHeaders("*") // Permite todos os cabeçalhos
                .allowCredentials(true); // Permite credenciais como cookies, se necessário
    }
}