package com.cts.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI premiumPaymentOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Premium & Payment Management Service")
                        .description("Microservice for Invoice and Payment processing")
                        .version("1.0"));
    }
}