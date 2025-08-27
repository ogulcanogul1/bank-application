package com.oglcn.bank.customer.application.service.handler;

import com.oglcn.bank.customer.application.service.dto.UpdateCustomerRequest;
import com.oglcn.bank.customer.application.service.dto.UpdateCustomerResponse;
import com.oglcn.bank.customer.application.service.exception.EntityNotFoundException;
import com.oglcn.bank.customer.application.service.mapper.CustomerDataMapper;
import com.oglcn.bank.customer.application.service.ports.output.CustomerRepository;
import com.oglcn.bank.customer.domain.core.CustomerDomainService;
import com.oglcn.bank.customer.domain.core.entity.Customer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class UpdateCustomerHandler {

    private final CustomerRepository customerRepository;
    private final CustomerDomainService customerDomainService;
    private final CustomerDataMapper customerDataMapper;

    public UpdateCustomerResponse handle(UUID customerId, UpdateCustomerRequest updateCustomerRequest){

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new EntityNotFoundException("Customer not found with id: " + customerId));

        customerDomainService.updateContactInformationAndAddress(
                customer,
                updateCustomerRequest.getContactInformation(),
                updateCustomerRequest.getAddress());

        customerRepository.saveCustomer(customer);

        return customerDataMapper.customerToUpdateCustomerResponse(customer);
    }
}
