package com.joseangel.user_service.config;

import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.tags.Tag;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI api() {
        return new OpenAPI()
                .info(new Info()
                        .title("User Service API")
                        .description("Servicio REST de usuarios")
                        .version("1.0"))
                .addTagsItem(new Tag()
                        .name("Users")
                        .description("Operaciones con usuarios"));
    }
}