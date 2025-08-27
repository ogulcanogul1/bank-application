package com.oglcn.bank.customer.application.service;

import com.oglcn.bank.customer.application.service.dto.*;
import com.oglcn.bank.customer.application.service.exception.EmailAlreadyExistsException;
import com.oglcn.bank.customer.application.service.exception.PhoneNumberAlreadyExistsException;
import com.oglcn.bank.customer.application.service.handler.*;
import com.oglcn.bank.customer.application.service.ports.input.service.CustomerApplicationService;
import com.oglcn.bank.customer.application.service.ports.output.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@RequiredArgsConstructor
@Service
public class CustomerApplicationServiceImpl implements CustomerApplicationService {


    private final CreateCustomerHandler createCustomerHandler;
    private final UpdateCustomerHandler updateCustomerHandler;

    private final GetCustomerByIdHandler getCustomerByIdHandler;
    private final GetCustomerByEmailHandler getCustomerByEmailHandler;
    private final GetCustomerByPhoneNumberHandler getCustomerByPhoneNumberHandler;

    private final CustomerRepository customerRepository;


    @Override
    public CreateCustomerResponse createCustomer(CreateCustomerRequest createCustomerRequest) {
        checkEmail(createCustomerRequest.getContactInformation().getEmail());
        checkPhoneNumber(createCustomerRequest.getContactInformation().getPhoneNumber());
        return createCustomerHandler.handle(createCustomerRequest);
    }

    @Override
    public UpdateCustomerResponse updateCustomer(UUID customerId, UpdateCustomerRequest updateRequest) {

        checkEmail(updateRequest.getContactInformation().getEmail());
        checkPhoneNumber(updateRequest.getContactInformation().getPhoneNumber());
        return updateCustomerHandler.handle(customerId,updateRequest);
    }

    @Override
    public CustomerDto getCustomerById(UUID customerId) {
        return getCustomerByIdHandler.handle(customerId);
    }

    @Override
    public CustomerDto getCustomerByEmail(String email) {
        return getCustomerByEmailHandler.handle(email);
    }

    @Override
    public CustomerDto getCustomerByPhone(String phoneNumber) {
        return getCustomerByPhoneNumberHandler.handle(phoneNumber);
    }


    private void checkEmail(String email){
        boolean control = customerRepository.existByEmail(email);
        if (control){
            throw new EmailAlreadyExistsException();
        }
    }

    private void checkPhoneNumber(String phoneNumber){
        boolean control = customerRepository.existByPhoneNumber(phoneNumber);
        if (control){
            throw new PhoneNumberAlreadyExistsException();
        }
    }

}
