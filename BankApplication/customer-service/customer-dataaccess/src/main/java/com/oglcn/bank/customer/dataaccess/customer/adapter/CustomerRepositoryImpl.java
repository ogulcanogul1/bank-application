package com.oglcn.bank.customer.dataaccess.customer.adapter;

import com.oglcn.bank.customer.application.service.ports.output.CustomerRepository;
import com.oglcn.bank.customer.dataaccess.customer.entity.CustomerEntity;
import com.oglcn.bank.customer.dataaccess.customer.mapper.CustomerDataAccessMapper;
import com.oglcn.bank.customer.dataaccess.customer.repository.CustomerJpaRepository;
import com.oglcn.bank.customer.domain.core.entity.Customer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Repository
public class CustomerRepositoryImpl implements CustomerRepository {
    private final CustomerJpaRepository customerJpaRepository;
    private final CustomerDataAccessMapper customerDataAccessMapper;
    @Override
    public Customer saveCustomer(Customer customer) {

        CustomerEntity customerEntity = customerDataAccessMapper.customerToCustomerEntity(customer);

        customerJpaRepository.save(customerEntity);
        return customerDataAccessMapper.customerEntityToCustomer(customerEntity);
    }

    @Override
    public Optional<Customer> findById(UUID customerId) {

        Optional<CustomerEntity> customerEntity = customerJpaRepository.findById(customerId);

        Customer customer = customerDataAccessMapper.customerEntityToCustomer(customerEntity.get());
        return Optional.ofNullable(customer);
    }
}
