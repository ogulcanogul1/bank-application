package com.oglcn.bank.account.application.domain.core.entity;

import com.oglcn.bank.valueobject.AccountStatus;

import java.time.ZonedDateTime;

public class AccountStatusHistory {
    private Integer id;
    private final AccountStatus accountStatus;
    private final ZonedDateTime changedAt;

    public AccountStatusHistory(AccountStatus accountStatus, ZonedDateTime transactionTime) {
        this.accountStatus = accountStatus;
        this.changedAt = transactionTime;
    }

    public Integer getId() {
        return id;
    }

    public AccountStatus getAccountStatus() {
        return accountStatus;
    }

    public ZonedDateTime getChangedAt() {
        return changedAt;
    }
}
