package com.oglcn.bank.customer.domain.core;

import com.oglcn.bank.customer.domain.core.entity.Address;
import com.oglcn.bank.customer.domain.core.entity.ContactInformation;
import com.oglcn.bank.customer.domain.core.entity.Customer;
import com.oglcn.bank.customer.domain.core.event.CustomerCreatedEvent;

public interface CustomerDomainService {

    CustomerCreatedEvent validateAndInitiateCustomer(Customer customer);

    void activateCustomer(Customer customer);
    void inactiveCustomer(Customer customer);
    void closeCustomer(Customer customer);
    void updateContactInformationAndAddress(Customer customer,ContactInformation contactInformation, Address address);

}
