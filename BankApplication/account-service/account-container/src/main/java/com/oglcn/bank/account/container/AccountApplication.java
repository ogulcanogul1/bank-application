package com.oglcn.bank.account.container;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@EnableJpaRepositories(basePackages = "com.oglcn.bank.account.dataaccess.repository")
@EntityScan(basePackages = "com.oglcn.bank.account.dataaccess.entity")
@SpringBootApplication(scanBasePackages = "com.oglcn.bank.account")
@EnableFeignClients("com.oglcn.bank.account.application.service")
public class AccountApplication
{
    public static void main( String[] args )
    {
        SpringApplication.run(AccountApplication.class, args);
    }
}
