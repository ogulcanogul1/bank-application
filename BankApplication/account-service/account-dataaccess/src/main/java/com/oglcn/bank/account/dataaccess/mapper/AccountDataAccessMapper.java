package com.oglcn.bank.account.dataaccess.mapper;

import com.oglcn.bank.account.application.domain.core.entity.Account;
import com.oglcn.bank.account.application.domain.core.entity.AccountStatusHistory;
import com.oglcn.bank.account.application.domain.core.valueobject.AccountNumber;
import com.oglcn.bank.account.application.domain.core.valueobject.Money;
import com.oglcn.bank.account.dataaccess.entity.AccountEntity;
import com.oglcn.bank.account.dataaccess.entity.AccountStatusHistoryEntity;
import com.oglcn.bank.valueobject.AccountId;
import com.oglcn.bank.valueobject.CustomerId;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AccountDataAccessMapper {
    public AccountEntity accountToAccountEntity(Account account){

        AccountEntity accountEntity = AccountEntity.builder()
                .id(account.getId().getValue())
                .customerId(account.getCustomerId().getValue())
                .accountNumber(account.getAccountNumber().getValue())
                .accountStatus(account.getAccountStatus())
                .amount(account.getMoney().getAmount())
                .accountType(account.getAccountType())
                .currency(account.getMoney().getCurrency())
                .build();

        accountEntity.addStatusHistory(account.getAccountStatusHistories());
        return accountEntity;
    }

    public Account accountEntityToAccount(AccountEntity accountEntity){
        Account account = Account.builder()
                .withId(new AccountId(accountEntity.getId()))
                .withCustomerId(new CustomerId(accountEntity.getCustomerId()))
                .withAccountStatus(accountEntity.getAccountStatus())
                .withAccountType(accountEntity.getAccountType())
                .withMoney(new Money(accountEntity.getAmount(),accountEntity.getCurrency()))
                .withAccountNumber(new AccountNumber(accountEntity.getAccountNumber()))
                .build();
        account.setAccountStatusHistories(accountStatusHistoryEntityToAccountStatusHistory(accountEntity.getAccountStatusHistories()));
        return account;
    }

    public List<AccountStatusHistoryEntity> accountStatusHistoryToAccountStatusHistoryEntity(
            List<AccountStatusHistory> accountStatusHistories){

        return accountStatusHistories.stream()
                .map(accountStatusHistory -> {
                    return new AccountStatusHistoryEntity(
                            accountStatusHistory.getId(),
                            accountStatusHistory.getAccountStatus(),
                            accountStatusHistory.getChangedAt()
                            );
                }).toList();
    }

    public List<AccountStatusHistory> accountStatusHistoryEntityToAccountStatusHistory(
            List<AccountStatusHistoryEntity> accountStatusHistories){

        return accountStatusHistories.stream()
                .map(accountStatusHistoryEntity -> {
                    return new AccountStatusHistory(
                            accountStatusHistoryEntity.getStatus(),
                            accountStatusHistoryEntity.getChangedAt()
                    );
                }).toList();
    }
}
