package com.oglcn.bank.customer.domain.core;

import com.oglcn.bank.customer.domain.core.entity.Address;
import com.oglcn.bank.customer.domain.core.entity.ContactInformation;
import com.oglcn.bank.customer.domain.core.entity.Customer;
import com.oglcn.bank.customer.domain.core.event.CustomerCreatedEvent;


public class CustomerDomainServiceImpl implements CustomerDomainService {
    @Override
    public CustomerCreatedEvent validateAndInitiateCustomer(Customer customer) {
        customer.validateCustomer();
        customer.initializeCustomer();

        return new CustomerCreatedEvent(customer.getFirstName(), customer.getLastName(), customer.getContactInformation().getEmail());

    }

    @Override
    public void activateCustomer(Customer customer) {
        customer.activeCustomer();
    }

    @Override
    public void inactiveCustomer(Customer customer) {
        customer.inactiveCustomer();
    }


    @Override
    public void closeCustomer(Customer customer) {
        customer.closeCustomer();
    }

    @Override
    public void updateContactInformationAndAddress(Customer customer,ContactInformation contactInformation, Address address) {
        customer.updateAddress(address);
        customer.updateContactInformation(contactInformation);
    }


}
