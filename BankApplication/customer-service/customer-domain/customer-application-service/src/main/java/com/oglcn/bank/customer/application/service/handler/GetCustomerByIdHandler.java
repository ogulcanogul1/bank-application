package com.oglcn.bank.customer.application.service.handler;

import com.oglcn.bank.customer.application.service.dto.CustomerDto;
import com.oglcn.bank.customer.application.service.mapper.CustomerDataMapper;
import com.oglcn.bank.customer.application.service.ports.output.CustomerRepository;
import com.oglcn.bank.customer.domain.core.entity.Customer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class GetCustomerByIdHandler {

    private final CustomerRepository customerRepository;

    private final CustomerDataMapper customerDataMapper;

    public CustomerDto getCustomerById(UUID customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + customerId));

        return customerDataMapper.customerToCustomerDto(customer);
    }
}
