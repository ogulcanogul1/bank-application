package com.oglcn.bank.customer.application.service.handler;

import com.oglcn.bank.customer.application.service.dto.CustomerDto;
import com.oglcn.bank.customer.application.service.mapper.CustomerDataMapper;
import com.oglcn.bank.customer.application.service.ports.output.CustomerRepository;
import com.oglcn.bank.customer.domain.core.entity.Customer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GetCustomerByEmailHandler {

    private final CustomerRepository customerRepository;
    private final CustomerDataMapper customerDataMapper;

    public CustomerDto getCustomerByEmail(
            String email
    ){
        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Customer not found with email: " + email));

        return customerDataMapper.customerToCustomerDto(customer);
    }

}
