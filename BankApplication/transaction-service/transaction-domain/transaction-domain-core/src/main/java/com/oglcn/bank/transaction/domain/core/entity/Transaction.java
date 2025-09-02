package com.oglcn.bank.transaction.domain.core.entity;

import com.oglcn.bank.entity.AggregateRoot;
import com.oglcn.bank.transaction.domain.core.exception.TransactionException;
import com.oglcn.bank.transaction.domain.core.valueObject.FailureReason;
import com.oglcn.bank.transaction.domain.core.valueObject.Money;
import com.oglcn.bank.valueobject.*;

import java.time.ZonedDateTime;
import java.util.UUID;

public class Transaction extends AggregateRoot<TransactionId> {

    private AccountId senderAccountId;
    private AccountId receiverAccountId;
    private Money money;
    private TransactionStatus status;
    private ZonedDateTime initiatedAt;
    private ZonedDateTime completedAt;
    private FailureReason failureReason;

    public void initializeTransaction(){
        super.setId(new TransactionId(UUID.randomUUID()));
        this.status=TransactionStatus.PENDING;
        this.initiatedAt=ZonedDateTime.now();
    }

    public void initializeReversedTransaction(){
        super.setId(new TransactionId(UUID.randomUUID()));
        this.status=TransactionStatus.PENDING;
        this.initiatedAt=ZonedDateTime.now();
    }

    public void transactionStatusSetSuccess(){
        if(this.status==TransactionStatus.SUCCESS){
            throw new TransactionException("status already success.");
        }
        this.status=TransactionStatus.SUCCESS;
        this.completedAt = ZonedDateTime.now();
    }

    public void transactionStatusSetFailed(){
        if(this.status==TransactionStatus.FAILED){
            throw  new TransactionException("status already failure.");
        }

        if(this.status==TransactionStatus.REVERSE_PENDING){
            this.status=TransactionStatus.REVERSE_FAILED;
        }
        else{
            this.status=TransactionStatus.FAILED;
        }
        this.completedAt = ZonedDateTime.now();
    }

    public void transactionStatusSetReservePending(){
        if(this.status != TransactionStatus.SUCCESS){
            throw  new TransactionException("current status :" + this.status + "expected currently status:SUCCESS");
        }
        this.status=TransactionStatus.REVERSE_PENDING;
    }

    public void transactionStatusSetReversed(){
        if(this.status != TransactionStatus.REVERSE_PENDING){
            throw  new TransactionException("current status :" + this.status + "expected currently status:REVERSE_PENDING");
        }
        this.status=TransactionStatus.REVERSED;
        this.completedAt = ZonedDateTime.now();
    }





    public AccountId getSenderAccountId() {
        return senderAccountId;
    }

    public AccountId getReceiverAccountId() {
        return receiverAccountId;
    }

    public Money getMoney() {
        return money;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public ZonedDateTime getInitiatedAt() {
        return initiatedAt;
    }

    public ZonedDateTime getCompletedAt() {
        return completedAt;
    }

    public FailureReason getFailureReason() {
        return failureReason;
    }

    public void setFailureReason(FailureReason failureReason) {
        this.failureReason = failureReason;
    }


    private Transaction(Builder builder) {
        super.setId(builder.id);
        this.senderAccountId = builder.senderAccountId;
        this.receiverAccountId = builder.receiverAccountId;
        this.money = builder.money;
        this.status = builder.status;
        this.initiatedAt = builder.initiatedAt;
        this.completedAt = builder.completedAt;
        this.failureReason = builder.failureReason;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private TransactionId id;
        private AccountId senderAccountId;
        private AccountId receiverAccountId;
        private Money money;
        private TransactionStatus status;
        private ZonedDateTime initiatedAt;
        private ZonedDateTime completedAt;
        private FailureReason failureReason;

        private Builder() { }

        public Builder withId(TransactionId id) {
            this.id = id;
            return this;
        }

        public Builder withSenderAccountId(AccountId senderAccountId) {
            this.senderAccountId = senderAccountId;
            return this;
        }

        public Builder withReceiverAccountId(AccountId receiverAccountId) {
            this.receiverAccountId = receiverAccountId;
            return this;
        }

        public Builder withMoney(Money money) {
            this.money = money;
            return this;
        }

        public Builder withStatus(TransactionStatus status) {
            this.status = status;
            return this;
        }

        public Builder withInitiatedAt(ZonedDateTime initiatedAt) {
            this.initiatedAt = initiatedAt;
            return this;
        }

        public Builder withCompletedAt(ZonedDateTime completedAt) {
            this.completedAt = completedAt;
            return this;
        }

        public Builder withFailureReason(FailureReason failureReason) {
            this.failureReason = failureReason;
            return this;
        }

        public Transaction build() {
            return new Transaction(this);
        }
    }


}
