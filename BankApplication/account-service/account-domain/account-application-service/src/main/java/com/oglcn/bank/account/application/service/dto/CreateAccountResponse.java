package com.oglcn.bank.account.application.service.dto;

import com.oglcn.bank.valueobject.AccountId;
import com.oglcn.bank.valueobject.CustomerId;

public record CreateAccountResponse(
        CustomerId customerId,
        AccountId accountId,
        String accountNumber
) {
}
