package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
@SpringBootApplication(scanBasePackages = {
        "com.example.config",
        "com.example.demo",
        "com.example.repositorydemo",  // for models, repositories, services, controllers
})
@EnableJpaRepositories(basePackages = {"com.example.repositorydemo"})
@EntityScan(basePackages = {"com.example.repositorydemo"})
public class RepositoryUsageApplication {
    public static void main(String[] args) {
        SpringApplication.run(RepositoryUsageApplication.class, args);
    }
}


