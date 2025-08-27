package com.oglcn.bank.customer.dataaccess.customer.repository;

import com.oglcn.bank.customer.dataaccess.customer.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CustomerJpaRepository extends JpaRepository<CustomerEntity, UUID> {
    CustomerEntity findByContactInformation_Email(String email);
    boolean existsByContactInformation_Email(String email);
    boolean existsByContactInformation_PhoneNumber(String phoneNumber);

    CustomerEntity findByContactInformation_PhoneNumber(String phoneNumber);
}
