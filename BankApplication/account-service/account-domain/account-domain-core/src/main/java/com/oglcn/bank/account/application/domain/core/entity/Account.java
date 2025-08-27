package com.oglcn.bank.account.application.domain.core.entity;

import com.oglcn.bank.entity.AggregateRoot;
import com.oglcn.bank.valueobject.*;

import java.time.ZonedDateTime;
import java.util.UUID;

public class Account extends AggregateRoot<AccountId> {

    private final CustomerId customerId;
    private final String accountNumber;
    private final AccountType accountType;

    private Money money;
    private AccountStatus accountStatus;
    private ZonedDateTime openingDate;
    private ZonedDateTime inactiveDate;
    private ZonedDateTime closingDate;



    public void initialiazeAccount(){
        super.setId(new AccountId(UUID.randomUUID()));
        accountSetActive();
        openingDate=ZonedDateTime.now();
        money = Money.ZERO;
    }

    public void accountSetActive(){

        if(this.accountStatus.equals(AccountStatus.ACTIVE)){
            throw new IllegalStateException("Account is already active");
        }

        this.accountStatus = AccountStatus.ACTIVE;
    }


    public void accountSetInactive(){
        if(this.accountStatus.equals(AccountStatus.INACTIVE)){
            throw new IllegalStateException("Account is already inactive");
        }
        this.accountStatus = AccountStatus.INACTIVE;
        this.inactiveDate = ZonedDateTime.now();
    }

    public void accountSetClosed(){
        if(this.accountStatus.equals(AccountStatus.CLOSED)){
            throw new IllegalStateException("Account is already closed");
        }
        this.accountStatus = AccountStatus.CLOSED;
        this.closingDate = ZonedDateTime.now();
    }


    public CustomerId getCustomerId() {
        return customerId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public Money getMoney() {
        return money;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public AccountStatus getAccountStatus() {
        return accountStatus;
    }



    public ZonedDateTime getOpeningDate() {
        return openingDate;
    }

    public ZonedDateTime getClosingDate() {
        return closingDate;
    }
    public ZonedDateTime getInactiveDate() {
        return inactiveDate;
    }

    private Account(Builder builder) {
        super.setId(builder.id);
        this.customerId = builder.customerId;
        this.accountNumber = builder.accountNumber;
        this.money = builder.money;
        this.accountType = builder.accountType;
        this.accountStatus = builder.accountStatus;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private CustomerId customerId;
        private String accountNumber;
        private Money money;
        private AccountType accountType;
        private AccountStatus accountStatus;
        private AccountId id;

        private Builder() {
        }

        public Builder withCustomerId(CustomerId customerId) {
            this.customerId = customerId;
            return this;
        }

        public Builder withAccountNumber(String accountNumber) {
            this.accountNumber = accountNumber;
            return this;
        }

        public Builder withMoney(Money money) {
            this.money = money;
            return this;
        }

        public Builder withAccountType(AccountType accountType) {
            this.accountType = accountType;
            return this;
        }

        public Builder withAccountStatus(AccountStatus accountStatus) {
            this.accountStatus = accountStatus;
            return this;
        }

        public Builder withId(AccountId id) {
            this.id = id;
            return this;
        }

        public Account build() {
            return new Account(this);
        }
    }
}
