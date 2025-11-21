package com.example.crud.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Catálogo In-Memory de Eventos y Venues",
                version = "1.0",
                description = "API REST que gestiona Eventos y Venues usando arquitectura por capas y almacenamiento en memoria. " +
                        "Este proyecto forma parte del módulo donde se implementan DTOs, controladores REST, servicios en memoria " +
                        "y manejo de errores básicos (400 y 404). Incluye documentación generada con OpenAPI/Swagger UI.",
                contact = @Contact(
                        name = "Equipo de Desarrollo",
                        email = "dev@example.com"
                ),
                license = @License(
                        name = "Apache 2.0"
                )
        )
)
public class OpenApiConfig {
}
