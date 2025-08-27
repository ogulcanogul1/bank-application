package com.oglcn.bank.customer.application.service.ports.input.service;

import com.oglcn.bank.customer.application.service.dto.CreateCustomerRequest;
import com.oglcn.bank.customer.application.service.dto.CreateCustomerResponse;
import com.oglcn.bank.customer.application.service.dto.CustomerDto;

import java.util.UUID;


public interface CustomerApplicationService {

    CreateCustomerResponse createCustomer(CreateCustomerRequest createCustomerRequest);
    CustomerDto getCustomerById(UUID customerId);

    CustomerDto getCustomerByEmail(String email);
}
