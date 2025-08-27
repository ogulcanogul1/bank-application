package com.oglcn.bank.customer.application.service.handler;

import com.oglcn.bank.customer.application.service.dto.CreateCustomerRequest;
import com.oglcn.bank.customer.application.service.dto.CreateCustomerResponse;
import com.oglcn.bank.customer.application.service.exception.EmailAlreadyExistsException;
import com.oglcn.bank.customer.application.service.exception.PhoneNumberAlreadyExistsException;
import com.oglcn.bank.customer.application.service.mapper.CustomerDataMapper;
import com.oglcn.bank.customer.application.service.ports.output.CustomerRepository;
import com.oglcn.bank.customer.domain.core.CustomerDomainService;
import com.oglcn.bank.customer.domain.core.entity.Customer;
import com.oglcn.bank.customer.domain.core.event.CustomerCreatedEvent;
import com.oglcn.bank.event.DomainEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class CreateCustomerHandler {

    private final DomainEvent<Object> customerCreatedEvent;
    private final CustomerDomainService customerDomainService;
    private final CustomerRepository customerRepository;
    private final CustomerDataMapper customerDataMapper;

    public CreateCustomerResponse createCustomer(CreateCustomerRequest createCustomerRequest){
        checkEmail(createCustomerRequest.getContactInformation().getEmail());
        checkPhoneNumber(createCustomerRequest.getContactInformation().getPhoneNumber());

        Customer customer = customerDataMapper.createCustomerRequestToCustomer(createCustomerRequest);
        CustomerCreatedEvent event = customerDomainService.validateAndInitiateCustomer(customer);
        customerRepository.saveCustomer(customer);

        customerCreatedEvent.publish(event);

       return customerDataMapper.customerToCreateCustomerResponse(customer);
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
