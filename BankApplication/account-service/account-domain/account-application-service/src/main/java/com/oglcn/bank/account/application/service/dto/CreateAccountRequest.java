package com.oglcn.bank.account.application.service.dto;

import com.oglcn.bank.valueobject.AccountType;
import com.oglcn.bank.valueobject.Currency;

import java.util.UUID;

public record CreateAccountRequest(UUID customerId,
                                   AccountType accountType,
                                   Integer initialPrice,
                                   Currency currency) {

}
