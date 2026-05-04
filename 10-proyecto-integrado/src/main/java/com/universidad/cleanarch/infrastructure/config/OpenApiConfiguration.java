package com.universidad.cleanarch.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * CAPA 4 — INFRAESTRUCTURA
 * Configuración de la documentación OpenAPI (Swagger).
 */
@Configuration
public class OpenApiConfiguration {

    @Bean
    public OpenAPI universityOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("UniversityMS API")
                        .description(
                            "Sistema de Gestión Universitaria — Proyecto educativo de Clean Architecture.\n\n" +
                            "Esta API demuestra la implementación de Clean Architecture en Java 21 con Spring Boot 3.\n\n" +
                            "**Capas del sistema:**\n" +
                            "- **Domain**: Entidades y reglas de negocio fundamentales\n" +
                            "- **Application**: Casos de uso (lo que el sistema puede hacer)\n" +
                            "- **Adapters**: Controllers REST y Adaptadores JPA\n" +
                            "- **Infrastructure**: Spring Boot, JPA, H2"
                        )
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Cátedra de Arquitectura de Software")
                                .email("arquitectura@universidad.edu")));
    }
}
