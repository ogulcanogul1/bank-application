package com.oglcn.bank.customer.dataaccess.customer.repository;

import com.oglcn.bank.customer.domain.core.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CustomerJpaRepository extends JpaRepository<Customer, UUID> {
}
