package com.oglcn.bank.customer.domain.core.entity;

import com.oglcn.bank.entity.AggregateRoot;
import com.oglcn.bank.valueobject.*;

import java.time.ZonedDateTime;

public class Account extends AggregateRoot<AccountId> {

    private final CustomerId customerId;
    private final String accountNumber;
    private final AccountType accountType;
    private final ZonedDateTime openingDate;
    private final Currency currency;

    private Money money;
    private AccountStatus accountStatus;
    private ZonedDateTime closingDate;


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

    public Currency getCurrency() {
        return currency;
    }

    public ZonedDateTime getOpeningDate() {
        return openingDate;
    }

    public ZonedDateTime getClosingDate() {
        return closingDate;
    }

    private Account(builder builder) {
        super.setId(builder.id);
        customerId = builder.customerId;
        accountNumber = builder.accountNumber;
        money = builder.money;
        accountType = builder.accountType;
        accountStatus = builder.accountStatus;
        currency = builder.currency;
        openingDate = builder.openingDate;
        closingDate = builder.closingDate;
    }


    public static final class builder {
        private CustomerId customerId;
        private String accountNumber;
        private Money money;
        private AccountType accountType;
        private AccountStatus accountStatus;
        private Currency currency;
        private ZonedDateTime openingDate;
        private ZonedDateTime closingDate;
        private AccountId id;

        private builder() {
        }

        public static builder anAccount() {
            return new builder();
        }

        public builder withCustomerId(CustomerId customerId) {
            this.customerId = customerId;
            return this;
        }

        public builder withAccountNumber(String accountNumber) {
            this.accountNumber = accountNumber;
            return this;
        }

        public builder withMoney(Money money) {
            this.money = money;
            return this;
        }

        public builder withAccountType(AccountType accountType) {
            this.accountType = accountType;
            return this;
        }

        public builder withAccountStatus(AccountStatus accountStatus) {
            this.accountStatus = accountStatus;
            return this;
        }

        public builder withCurrency(Currency currency) {
            this.currency = currency;
            return this;
        }

        public builder withOpeningDate(ZonedDateTime openingDate) {
            this.openingDate = openingDate;
            return this;
        }

        public builder withClosingDate(ZonedDateTime closingDate) {
            this.closingDate = closingDate;
            return this;
        }

        public builder withId(AccountId id) {
            this.id = id;
            return this;
        }

        public Account build() {
            return new Account(this);
        }
    }
}
