package com.insurepro.auth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
@EnableJpaRepositories(basePackages = "com.insurepro.auth.repository")
public class LoginPageApplication {
    public static void main(String[] args) {
        SpringApplication.run(LoginPageApplication.class, args);
    }
}