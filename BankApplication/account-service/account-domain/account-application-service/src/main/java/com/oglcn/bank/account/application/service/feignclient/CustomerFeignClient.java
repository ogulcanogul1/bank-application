package com.oglcn.bank.account.application.service.feignclient;

import com.oglcn.bank.response.ApiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.UUID;

@FeignClient("customer")
public interface CustomerFeignClient {
    @GetMapping(value = "/api/v1/customers/isCustomerExists/{customerId}",consumes ="application/json" )
    ResponseEntity<ApiResponse<Boolean>> isCustomerExists(@PathVariable UUID customerId);
}


