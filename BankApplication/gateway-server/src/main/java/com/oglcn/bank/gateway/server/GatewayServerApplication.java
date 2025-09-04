package com.oglcn.bank.gateway.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GatewayServerApplication
{
    public static void main( String[] args )
    {
        SpringApplication.run(GatewayServerApplication.class, args);
    }

    @Bean
    public RouteLocator eazyBankRouteConfig(RouteLocatorBuilder routeLocatorBuilder) {
        return routeLocatorBuilder.routes()
                .route(p -> p
                        .path("/bank/accounts/**")
                        .filters( f -> f.rewritePath("/bank/accounts/(?<segment>.*)","/${segment}"))
                        .uri("lb://ACCOUNT"))
                .route(p -> p
                        .path("/bank/transactions/**")
                        .filters( f -> f.rewritePath("/bank/transactions/(?<segment>.*)","/${segment}"))
                        .uri("lb://TRANSACTION"))
                .route(p -> p
                        .path("/bank/customers/**")
                        .filters( f -> f.rewritePath("/bank/customers/(?<segment>.*)","/${segment}"))
                        .uri("lb://CUSTOMER")).build();


    }
}
