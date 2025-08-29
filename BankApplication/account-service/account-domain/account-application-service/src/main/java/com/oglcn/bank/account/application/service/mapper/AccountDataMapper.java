package com.oglcn.bank.account.application.service.mapper;

import com.oglcn.bank.account.application.domain.core.entity.Account;
import com.oglcn.bank.account.application.domain.core.valueobject.AccountNumber;
import com.oglcn.bank.account.application.domain.core.valueobject.Money;
import com.oglcn.bank.account.application.service.dto.AccountDto;
import com.oglcn.bank.account.application.service.dto.CreateAccountRequest;
import com.oglcn.bank.valueobject.AccountId;
import com.oglcn.bank.valueobject.CustomerId;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class AccountDataMapper {

    public Account createAccountRequestToAccount(CreateAccountRequest createAccountRequest) {
        return Account.builder()
                .withAccountType(createAccountRequest.accountType())
                .withMoney(new Money(new BigDecimal(createAccountRequest.initialPrice()),createAccountRequest.currency()))
                .withCustomerId(new CustomerId(createAccountRequest.customerId()))
                .build();
    }

    public AccountDto accountToAccountDto(Account account) {
        return new AccountDto(
                account.getId().getValue(),
                account.getCustomerId().getValue(),
                account.getAccountNumber().getValue(),
                account.getAccountType(),
                account.getMoney().getAmount(),
                account.getMoney().getCurrency(),
                account.getAccountStatus()
        );
    }

    public Account accountDtoToAccount(AccountDto accountDto) {
        return Account.builder()
                .withId(new AccountId(accountDto.accountId()))
                .withCustomerId(new CustomerId(accountDto.customerId()))
                .withAccountNumber(new AccountNumber(accountDto.accountNumber()))
                .withAccountType(accountDto.accountType())
                .withMoney(new Money(accountDto.amount(), accountDto.currency()))
                .withAccountStatus(accountDto.accountStatus())
                .build();

    }
}
