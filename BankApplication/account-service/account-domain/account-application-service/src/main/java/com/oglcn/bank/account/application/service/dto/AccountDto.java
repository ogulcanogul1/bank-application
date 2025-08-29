package com.oglcn.bank.account.application.service.dto;

import com.oglcn.bank.valueobject.AccountStatus;
import com.oglcn.bank.valueobject.AccountType;
import com.oglcn.bank.valueobject.Currency;

import java.math.BigDecimal;
import java.util.UUID;

public record AccountDto(
        UUID accountId,
        UUID customerId,
        String accountNumber,
        AccountType accountType,
        BigDecimal amount,
        Currency currency,
        AccountStatus accountStatus
) {
}
//private final CustomerId customerId;
//private AccountNumber accountNumber;
//private final AccountType accountType;
//
//private final Money money;
//private AccountStatus accountStatus;