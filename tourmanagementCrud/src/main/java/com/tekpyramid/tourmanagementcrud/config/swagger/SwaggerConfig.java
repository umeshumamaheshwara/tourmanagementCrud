/*
package com.tekpyramid.tourmanagementcrud.config.swagger;


import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"))
                .components(
                        new Components()
                                .addSecuritySchemes(
                                        "bearerAuth",
                                        new SecurityScheme()
                                                .type(SecurityScheme.Type.HTTP)
                                                .scheme("bearer")
                                                .bearerFormat("JWT")));
    }
}*/


package com.tekpyramid.tourmanagementcrud.config.swagger;

import io.swagger.v3.oas.models.*;
import io.swagger.v3.oas.models.info.*;
import io.swagger.v3.oas.models.security.*;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()

                //  1. API INFO (Title, Version, Description)
                .info(new Info()
                        .title("Tour Management API 🚀🍔")
                        .version("1.0")
                        .description("API documentation for Tour Management System")

                        //  2. Contact Info
                        .contact(new Contact()
                                .name("Umamaheshwara N")
                                .email("umeshumesh0904@gmail.com")
                                .url("https://yourwebsite.com"))

                        //  3. License Info
                        .license(new License()
                                .name("Apache 2.0")
                                .url("http://springdoc.org")))

                //  4. Server (Change base URL)
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8081")
                                .description("Local Server"),
                        new Server()
                                .url("https://api.production.com")
                                .description("Production Server")
                ))


                //  6. Security (JWT)
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"))
                .components(new Components()
                        .addSecuritySchemes(
                                "bearerAuth",
                                new SecurityScheme()
                                        .name("Authorization")
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                        )
                );
    }
}