package com.oglcn.bank.customer.application.service.handler;

import com.oglcn.bank.customer.application.service.dto.CustomerDto;
import com.oglcn.bank.customer.application.service.exception.EntityNotFoundException;
import com.oglcn.bank.customer.application.service.mapper.CustomerDataMapper;
import com.oglcn.bank.customer.application.service.ports.output.CustomerRepository;
import com.oglcn.bank.customer.domain.core.entity.Customer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GetCustomerByPhoneNumberHandler {
    private final CustomerRepository customerRepository;
    private final CustomerDataMapper customerDataMapper;

    public CustomerDto handle(String phoneNumber){
        Customer customer = customerRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new EntityNotFoundException("Customer not found with phone number: " + phoneNumber));

        return customerDataMapper.customerToCustomerDto(customer);

    }
}
