package com.oglcn.bank.customer.application.service.ports.input.service;

import com.oglcn.bank.customer.application.service.dto.*;

import java.util.UUID;


public interface CustomerApplicationService {

    CreateCustomerResponse createCustomer(CreateCustomerRequest createCustomerRequest);
    UpdateCustomerResponse updateCustomer(UUID customerId, UpdateCustomerRequest updateRequest);

    CustomerDto getCustomerById(UUID customerId);

    CustomerDto getCustomerByEmail(String email);

    CustomerDto getCustomerByPhone(String phoneNumber);
    public boolean isCustomerExists(UUID customerId);


}
