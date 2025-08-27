package com.oglcn.bank.customer.dataaccess.customer.mapper;

import com.oglcn.bank.customer.dataaccess.customer.entity.CustomerEntity;
import com.oglcn.bank.customer.domain.core.entity.Customer;
import org.springframework.stereotype.Component;

@Component
public class CustomerDataAccessMapper {

    public Customer customerEntityToCustomer(CustomerEntity customerEntity) {

        return new Customer(
                customerEntity.getId(),
                customerEntity.getFirstName(),
                customerEntity.getLastName(),
                customerEntity.getAddress(),
                customerEntity.getContactInformation(),
                customerEntity.getCreatedAt(),
                customerEntity.getCustomerStatus()
        );
    }



    public CustomerEntity customerToCustomerEntity(Customer customer) {
        return CustomerEntity.builder()
                .id(customer.getId().getValue())
                .firstName(customer.getFirstName())
                .lastName(customer.getLastName())
                .address(customer.getAddress())
                .contactInformation(customer.getContactInformation())
                .createdAt(customer.getCreatedAt())
                .customerStatus(customer.getCustomerStatus())
                .build();
    }


}
