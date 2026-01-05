package com.learnlytica.banking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableJpaAuditing
@EnableTransactionManagement
public class BankingApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankingApplication.class, args);
        System.out.println("\n===========================================");
        System.out.println("  Banking Application Started Successfully");
        System.out.println("  Swagger UI: http://localhost:8080/api/swagger-ui.html");
        System.out.println("  API Docs: http://localhost:8080/api/api-docs");
        System.out.println("===========================================\n");
    }
}
