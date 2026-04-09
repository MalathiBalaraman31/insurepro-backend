package com.insurepro.auth.config;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.models.OpenAPI;
	import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@SecurityRequirement(name = "Bearer Authentication")
public class SwaggerConfig {

    @Bean
    OpenAPI openAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("InsurePro API")
                .version("v1.0.0")
                .description("Insurance Auth Module")
            );
    }
}

