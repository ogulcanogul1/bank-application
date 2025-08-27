package com.oglcn.bank.customer.container;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.oglcn.bank.customer")
@EnableJpaRepositories(basePackages = "com.oglcn.bank.customer.dataaccess.customer.repository")
@EntityScan(basePackages = "com.oglcn.bank.customer.dataaccess.customer.entity")
public class BankApplication {
    public static void main(String[] args) {
        SpringApplication.run(BankApplication.class, args);
    }
}
