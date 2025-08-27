package com.oglcn.bank.customer.application.service.ports.output;

import com.oglcn.bank.customer.domain.core.entity.Customer;

import java.util.Optional;
import java.util.UUID;


public interface CustomerRepository {

    Customer saveCustomer(Customer customer);
    Optional<Customer> findById(UUID customerId);
    Optional<Customer> findByEmail(String email);

    boolean existByEmail(String email);
    boolean existByPhoneNumber(String phoneNumber);
    Optional<Customer> findByPhoneNumber(String phoneNumber);
}
