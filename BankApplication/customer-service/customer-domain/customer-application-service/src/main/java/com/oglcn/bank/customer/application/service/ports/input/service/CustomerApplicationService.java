package com.oglcn.bank.customer.application.service.ports.input.service;

import com.oglcn.bank.customer.application.service.dto.CreateCustomerRequest;

public interface CustomerApplicationService {

    void createCustomer(CreateCustomerRequest createCustomerRequest);
}
