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
    public Optional<Customer> findByPhoneNumber(String phoneNumber) {
        CustomerEntity customerEntity = customerJpaRepository.findByContactInformation_PhoneNumber(phoneNumber);
        return Optional.ofNullable(customerDataAccessMapper.customerEntityToCustomer(customerEntity));
    }

    @Override
    public Optional<Customer> findByEmail(String email) {
        CustomerEntity customerEntity = customerJpaRepository.findByContactInformation_Email(email);
        Customer customer = customerDataAccessMapper.customerEntityToCustomer(customerEntity);
        return Optional.of(customer);
    }

    @Override
    public boolean existByEmail(String email) {
        return customerJpaRepository.existsByContactInformation_Email(email);
    }

    @Override
    public boolean existByPhoneNumber(String phoneNumber) {
        return customerJpaRepository.existsByContactInformation_PhoneNumber(phoneNumber);
    }

    @Override
    public Customer saveCustomer(Customer customer) {

        CustomerEntity customerEntity = customerDataAccessMapper.customerToCustomerEntity(customer);

        customerJpaRepository.save(customerEntity);
        return customerDataAccessMapper.customerEntityToCustomer(customerEntity);
    }

    @Override
    public Optional<Customer> findById(UUID customerId) {

        Optional<CustomerEntity> customerEntity = customerJpaRepository.findById(customerId);


        Customer customer;
        if (customerEntity.isPresent()) {
            customer = customerDataAccessMapper.customerEntityToCustomer(customerEntity.get());
        }
        else{
            customer = null;
        }

        return Optional.ofNullable(customer);
    }
}
