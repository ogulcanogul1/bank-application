package com.oglcn.bank.customer.domain.core;

import com.oglcn.bank.customer.domain.core.entity.Customer;

public interface OrderDomainService {

    void validateAndInitiateCustomer(Customer customer);

}
