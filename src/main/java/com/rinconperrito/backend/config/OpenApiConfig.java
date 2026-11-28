package com.rinconperrito.backend.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Configuración de Swagger (OpenAPI) para mostrar todos los endpoints y permitir probar con token JWT
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI rinconPerritoOpenAPI() {
        final String securitySchemeName = "bearerAuth";

        // Define el título que sale arriba en Swagger y agrega el botón "Authorize" para pegar el JWT
        return new OpenAPI()
                .info(new Info()
                        .title("API El Rincón del Perrito")
                        .version("1.0.0")
                        .description("Endpoints REST del backend de El Rincón del Perrito (Productos, Categorías, Usuarios, Órdenes y Auth JWT)"))
                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
                .components(new Components()
                        .addSecuritySchemes(securitySchemeName, new SecurityScheme()
                                .name(securitySchemeName)
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")));
    }
}
