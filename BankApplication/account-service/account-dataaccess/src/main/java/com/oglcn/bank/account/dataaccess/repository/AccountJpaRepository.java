package com.oglcn.bank.account.dataaccess.repository;

import com.oglcn.bank.account.dataaccess.entity.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface AccountJpaRepository extends JpaRepository<AccountEntity, UUID> {
    boolean existsByAccountNumber(String accountNumber);

    @Query("SELECT a FROM AccountEntity a LEFT JOIN FETCH a.accountStatusHistories WHERE a.id = :id")
    Optional<AccountEntity> findByIdWithHistories(@Param("id") UUID id);
}
