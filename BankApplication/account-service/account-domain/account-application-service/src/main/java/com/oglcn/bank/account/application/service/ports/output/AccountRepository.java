package com.oglcn.bank.account.application.service.ports.output;

import com.oglcn.bank.account.application.domain.core.entity.Account;

import java.util.Optional;
import java.util.UUID;

public interface AccountRepository {
    Account save(Account account);
    Optional<Account> findById(UUID accountId);
    boolean existsByAccountNumber(String accountNumber);

    Optional<Account> findByIdWithHistories(UUID accountId);
}
