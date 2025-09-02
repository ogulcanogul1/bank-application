package com.oglcn.bank.account.application.domain.core.entity;

import com.oglcn.bank.account.application.domain.core.valueobject.AccountNumber;
import com.oglcn.bank.account.application.domain.core.valueobject.Money;
import com.oglcn.bank.entity.AggregateRoot;
import com.oglcn.bank.valueobject.AccountId;
import com.oglcn.bank.valueobject.AccountStatus;
import com.oglcn.bank.valueobject.AccountType;
import com.oglcn.bank.valueobject.CustomerId;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Account extends AggregateRoot<AccountId> {

    private final CustomerId customerId;
    private AccountNumber accountNumber;
    private final AccountType accountType;

    private Money money;
    private AccountStatus accountStatus;


    public void setMoney(Money money) {
        if (money == null) {
            throw new IllegalArgumentException("money cannot be null");
        }

        if(!money.isGreaterThanZero()){
            throw new IllegalArgumentException("money must be greater than zero");
        }
        this.money = money;
    }

    private List<AccountStatusHistory> accountStatusHistories = new ArrayList<>();

    public void setAccountStatusHistories(List<AccountStatusHistory> accountStatusHistories) {
        this.accountStatusHistories = new ArrayList<>(accountStatusHistories);
    }

    public void assignAccountNumber(AccountNumber accountNumber) {
        if(accountNumber == null)
            throw new IllegalArgumentException("Account number cannot be null");
        if(this.accountNumber != null){
            throw new IllegalStateException("Account number already assigned");
        }
        this.accountNumber = accountNumber;
    }


    public void initialiazeAccount(){
        super.setId(new AccountId(UUID.randomUUID()));
        accountSetActive();
    }

    private static void validateCustomerId(CustomerId customerId){
        if(customerId == null){
            throw new IllegalArgumentException("CustomerId is null");
        }
    }

    public void accountSetActive(){

        if(this.accountStatus == null){
            initialStatusConfig();
            return;
        }
        if(this.accountStatus.equals(AccountStatus.ACTIVE)){
            throw new IllegalStateException("Account is already active");
        }
        this.accountStatus = AccountStatus.ACTIVE;
        accountStatusHistories.add(new AccountStatusHistory(AccountStatus.ACTIVE, ZonedDateTime.now()));

    }

    private void initialStatusConfig(){
        this.accountStatus = AccountStatus.ACTIVE;
        accountStatusHistories.add(new AccountStatusHistory(AccountStatus.ACTIVE, ZonedDateTime.now()));
    }


    public void accountSetInactive(){
        if(this.accountStatus.equals(AccountStatus.INACTIVE)){
            throw new IllegalStateException("Account is already inactive");
        }
        this.accountStatus = AccountStatus.INACTIVE;
        accountStatusHistories.add(new AccountStatusHistory(AccountStatus.INACTIVE, ZonedDateTime.now()));
    }

    public void accountSetClosed(){
        if(this.accountStatus.equals(AccountStatus.CLOSED)){
            throw new IllegalStateException("Account is already closed");
        }
        this.accountStatus = AccountStatus.CLOSED;
        accountStatusHistories.add(new AccountStatusHistory(AccountStatus.CLOSED, ZonedDateTime.now()));
    }


    public CustomerId getCustomerId() {
        return customerId;
    }

    public AccountNumber getAccountNumber() {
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

    public List<AccountStatusHistory> getAccountStatusHistories() {
        return accountStatusHistories;
    }




    private Account(Builder builder) {
        super.setId(builder.id);
        this.customerId = builder.customerId;
        this.money = builder.money;
        this.accountType = builder.accountType;
        this.accountStatus = builder.accountStatus;
        this.accountNumber = builder.accountNumber;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private CustomerId customerId;
        private Money money;
        private AccountType accountType;
        private AccountStatus accountStatus;
        private AccountNumber accountNumber;
        private AccountId id;

        private Builder() {
        }

        public Builder withCustomerId(CustomerId customerId) {
            this.customerId = customerId;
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

        public Builder withAccountNumber(AccountNumber accountNumber) {
            this.accountNumber = accountNumber;
            return this;
        }

        public Builder withId(AccountId id) {
            this.id = id;
            return this;
        }

        public Account build() {
            validateCustomerId(customerId);
            return new Account(this);
        }
    }
}
