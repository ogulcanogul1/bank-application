package com.oglcn.bank.customer.application.service;

import com.oglcn.bank.customer.application.service.dto.CreateCustomerRequest;
import com.oglcn.bank.customer.application.service.dto.CreateCustomerResponse;
import com.oglcn.bank.customer.application.service.dto.CustomerDto;
import com.oglcn.bank.customer.application.service.handler.CreateCustomerHandler;
import com.oglcn.bank.customer.application.service.handler.GetCustomerByEmailHandler;
import com.oglcn.bank.customer.application.service.handler.GetCustomerByIdHandler;
import com.oglcn.bank.customer.application.service.ports.input.service.CustomerApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@RequiredArgsConstructor
@Service
public class CustomerApplicationServiceImpl implements CustomerApplicationService {


    private final CreateCustomerHandler createCustomerHandler;
    private final GetCustomerByIdHandler getCustomerByIdHandler;
    private final GetCustomerByEmailHandler getCustomerByEmailHandler;


    @Override
    public CreateCustomerResponse createCustomer(CreateCustomerRequest createCustomerRequest) {
        return createCustomerHandler.createCustomer(createCustomerRequest);
    }

    @Override
    public CustomerDto getCustomerById(UUID customerId) {
        return getCustomerByIdHandler.getCustomerById(customerId);
    }

    @Override
    public CustomerDto getCustomerByEmail(String email) {
        return getCustomerByEmailHandler.getCustomerByEmail(email);
    }

}
