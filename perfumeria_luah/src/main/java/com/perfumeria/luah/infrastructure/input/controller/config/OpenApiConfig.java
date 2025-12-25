package com.perfumeria.luah.infrastructure.input.controller.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI perfumeriaOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Perfumería Luah")
                        .description("Sistema de gestión de perfumes con Arquitectura Hexagonal, Postgres y Redis")
                        .version("v1.0.0")
                        .license(new License().name("Apache 2.0").url("http://springdoc.org")));
    }
}