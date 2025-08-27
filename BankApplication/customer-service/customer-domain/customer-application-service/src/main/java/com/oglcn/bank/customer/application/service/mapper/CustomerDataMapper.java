package com.oglcn.bank.customer.application.service.mapper;

import com.oglcn.bank.customer.application.service.dto.CreateCustomerRequest;
import com.oglcn.bank.customer.application.service.dto.CreateCustomerResponse;
import com.oglcn.bank.customer.application.service.dto.CustomerDto;
import com.oglcn.bank.customer.application.service.dto.UpdateCustomerResponse;
import com.oglcn.bank.customer.domain.core.entity.Customer;
import org.springframework.stereotype.Component;

@Component
public class CustomerDataMapper {

    public Customer createCustomerRequestToCustomer(CreateCustomerRequest createCustomerRequest){
        return Customer.builder()
                .withFirstName(createCustomerRequest.getFirstName())
                .withLastName(createCustomerRequest.getLastName())
                .withAddress(createCustomerRequest.getAddress())
                .withContactInformation(createCustomerRequest.getContactInformation())
                .build();

    }

    public CreateCustomerResponse customerToCreateCustomerResponse(Customer customer){
        return new CreateCustomerResponse(customer.getId());
    }

    public CustomerDto customerToCustomerDto(Customer customer){
        return new CustomerDto(
                customer.getFirstName(),
                customer.getLastName(),
                customer.getAddress(),
                customer.getContactInformation(),
                customer.getCreatedAt(),
                customer.getCustomerStatus()
        );
    }

    public UpdateCustomerResponse customerToUpdateCustomerResponse(Customer customer){
        return new UpdateCustomerResponse(
                customer.getFirstName(),
                customer.getLastName(),
                customer.getAddress(),
                customer.getContactInformation(),
                customer.getCreatedAt(),
                customer.getCustomerStatus()
        );
    }

}
