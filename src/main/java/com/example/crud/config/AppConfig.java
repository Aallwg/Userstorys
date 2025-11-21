package com.example.crud.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
public class AppConfig {

    /**
     * Bean visible solo cuando el perfil activo es "dev".
     * Útil para crear datos dummy o configuraciones locales.
     */
    @Bean
    @Profile("dev")
    public String devConfig() {
        System.out.println(" Perfil DEV activo: usando almacenamiento en memoria");
        return "dev-config";
    }

    /**
     * Bean visible solo cuando el perfil activo es "test".
     * Útil para pruebas unitarias o de integración.
     */
    @Bean
    @Profile("test")
    public String testConfig() {
        System.out.println(" Perfil TEST activo: repositorio en memoria para pruebas");
        return "test-config";
    }
}
