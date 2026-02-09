package com.example.cursosdisciplinas.controller;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI customOpenAPI(){
        return new OpenAPI()
                .info(new Info()
                        .title("Sistema de Cadastro de Cursos e Disciplinas")
                        .version("1.0")
                        .description("Projeto avaliativo expondo relacionamento entre cursos e disciplinas")
                );
    }
}
