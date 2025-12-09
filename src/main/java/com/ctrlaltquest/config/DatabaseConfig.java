package com.ctrlaltquest.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableJpaRepositories(basePackages = "com.ctrlaltquest.repository")
@EnableTransactionManagement
public class DatabaseConfig {
    // Agrega DataSource custom si necesitas, pero Spring Boot lo maneja via properties
}