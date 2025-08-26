package com.oglcn.bank.customer.application.service.ports;

import com.oglcn.bank.customer.application.service.dto.CreateCustomerRequest;
import com.oglcn.bank.customer.application.service.handler.CreateCustomerHandler;
import com.oglcn.bank.customer.application.service.ports.input.service.CustomerApplicationService;
import com.oglcn.bank.customer.application.service.ports.output.CustomerRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CustomerApplicationServiceImpl implements CustomerApplicationService {

    private final CustomerRepository customerRepository;
    private final CreateCustomerHandler createCustomerHandler;

    @Override
    public void createCustomer(CreateCustomerRequest createCustomerRequest) {
        createCustomerHandler.createCustomer(createCustomerRequest);
    }
}
