package com.oglcn.bank.transaction.container;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EnableJpaRepositories(basePackages = "com.oglcn.bank.transaction.dataaccess.repository")
@EntityScan(basePackages = "com.oglcn.bank.transaction.dataaccess.entity")
@SpringBootApplication(scanBasePackages = "com.oglcn.bank.transaction")
public class TransactionApplication
{
    public static void main( String[] args )
    {
        SpringApplication.run(TransactionApplication.class, args);
    }
}
