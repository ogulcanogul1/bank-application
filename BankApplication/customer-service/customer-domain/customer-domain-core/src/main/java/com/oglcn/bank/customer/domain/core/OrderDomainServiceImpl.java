package com.oglcn.bank.customer.domain.core;

import com.oglcn.bank.customer.domain.core.entity.Customer;
import com.oglcn.bank.customer.domain.core.event.CustomerCreatedEvent;


public class OrderDomainServiceImpl implements OrderDomainService {
    @Override
    public void validateAndInitiateCustomer(Customer customer) {
        customer.validateCustomer();
        customer.initializeCustomer();

        return new CustomerCreatedEvent();
    }
}
